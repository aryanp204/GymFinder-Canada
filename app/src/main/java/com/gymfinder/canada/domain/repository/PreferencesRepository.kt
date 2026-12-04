package com.gymfinder.canada.domain.repository

import com.gymfinder.canada.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow

interface PreferencesRepository {
    val themeMode: Flow<ThemeMode>
    val selectedCityId: Flow<String>
    suspend fun setThemeMode(mode: ThemeMode)
    suspend fun setSelectedCityId(cityId: String)
}
