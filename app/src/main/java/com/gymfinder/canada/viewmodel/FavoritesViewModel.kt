package com.gymfinder.canada.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.gymfinder.canada.di.AppContainerProvider
import com.gymfinder.canada.domain.model.Gym
import com.gymfinder.canada.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FavoritesUiState(
    val favoriteGyms: List<Gym> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false
)

class FavoritesViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository: FavoritesRepository = AppContainerProvider.getContainer(application).favoritesRepository

    private val _uiState = MutableStateFlow(FavoritesUiState())
    val uiState: StateFlow<FavoritesUiState> = _uiState.asStateFlow()

    init {
        loadFavorites()
    }

    private fun loadFavorites() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            repository.getFavoriteGyms().collectLatest { list ->
                _uiState.update {
                    it.copy(
                        favoriteGyms = list,
                        isLoading = false
                    )
                }
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun toggleFavorite(gymId: String) {
        viewModelScope.launch {
            repository.toggleFavorite(gymId)
        }
    }
}
