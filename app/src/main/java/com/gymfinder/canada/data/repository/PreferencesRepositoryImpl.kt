package com.gymfinder.canada.data.repository

import com.gymfinder.canada.data.preferences.UserPreferences
import com.gymfinder.canada.domain.model.ThemeMode
import com.gymfinder.canada.domain.repository.PreferencesRepository
import kotlinx.coroutines.flow.Flow

class PreferencesRepositoryImpl(
    private val userPreferences: UserPreferences
) : PreferencesRepository {

    override val themeMode: Flow<ThemeMode> = userPreferences.themeMode
    override val selectedCityId: Flow<String> = userPreferences.selectedCityId

    override suspend fun setThemeMode(mode: ThemeMode) {
        userPreferences.setThemeMode(mode)
    }

    override suspend fun setSelectedCityId(cityId: String) {
        userPreferences.setSelectedCityId(cityId)
    }
}
