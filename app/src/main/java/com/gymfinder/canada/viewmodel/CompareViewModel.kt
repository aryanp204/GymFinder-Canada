package com.gymfinder.canada.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.gymfinder.canada.di.AppContainerProvider
import com.gymfinder.canada.domain.model.Gym
import com.gymfinder.canada.domain.repository.GymRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CompareUiState(
    val allGyms: List<Gym> = emptyList(),
    val slot1Gym: Gym? = null,
    val slot2Gym: Gym? = null,
    val slot1Id: String? = null,
    val slot2Id: String? = null,
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val message: String? = null
)

class CompareViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository: GymRepository = AppContainerProvider.getContainer(application).gymRepository

    private val _uiState = MutableStateFlow(CompareUiState())
    val uiState: StateFlow<CompareUiState> = _uiState.asStateFlow()

    init {
        observeAllGyms()
    }

    private fun observeAllGyms() {
        viewModelScope.launch {
            repository.getAllGyms().collectLatest { list ->
                _uiState.update { it.copy(allGyms = list) }
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectGymForSlot(slotIndex: Int, gymId: String) {
        if (slotIndex == 1) {
            _uiState.update { it.copy(slot1Id = gymId) }
            observeGym(1, gymId)
        } else if (slotIndex == 2) {
            _uiState.update { it.copy(slot2Id = gymId) }
            observeGym(2, gymId)
        }
    }

    fun addGymToCompare(gymId: String): Boolean {
        val current = _uiState.value
        if (current.slot1Id == gymId || current.slot2Id == gymId) {
            _uiState.update { it.copy(message = "This gym is already selected for comparison.") }
            return false
        }
        if (current.slot1Id == null) {
            selectGymForSlot(1, gymId)
            _uiState.update { it.copy(message = "Added to comparison slot 1.") }
            return true
        }
        if (current.slot2Id == null) {
            selectGymForSlot(2, gymId)
            _uiState.update { it.copy(message = "Added to comparison slot 2.") }
            return true
        }
        _uiState.update { it.copy(message = "Comparison slots full. Select a slot to replace.") }
        return false
    }

    fun removeSlot(slotIndex: Int) {
        if (slotIndex == 1) {
            _uiState.update { it.copy(slot1Id = null, slot1Gym = null) }
        } else if (slotIndex == 2) {
            _uiState.update { it.copy(slot2Id = null, slot2Gym = null) }
        }
    }

    fun clearComparison() {
        _uiState.update {
            CompareUiState(allGyms = _uiState.value.allGyms)
        }
    }

    fun clearMessage() {
        _uiState.update { it.copy(message = null) }
    }

    private fun observeGym(slotIndex: Int, gymId: String) {
        viewModelScope.launch {
            repository.getGymById(gymId).collectLatest { gym ->
                if (slotIndex == 1) {
                    _uiState.update { it.copy(slot1Gym = gym) }
                } else {
                    _uiState.update { it.copy(slot2Gym = gym) }
                }
            }
        }
    }
}
