package com.gymfinder.canada.di

import android.content.Context
import com.gymfinder.canada.data.local.database.GymDatabase
import com.gymfinder.canada.data.preferences.UserPreferences
import com.gymfinder.canada.data.repository.FavoritesRepositoryImpl
import com.gymfinder.canada.data.repository.GymRepositoryImpl
import com.gymfinder.canada.data.repository.PreferencesRepositoryImpl
import com.gymfinder.canada.domain.repository.FavoritesRepository
import com.gymfinder.canada.domain.repository.GymRepository
import com.gymfinder.canada.domain.repository.PreferencesRepository
import com.gymfinder.canada.util.CityDataProvider

class AppContainer(context: Context) {

    val database: GymDatabase by lazy {
        GymDatabase.getDatabase(context)
    }

    val gymRepository: GymRepository by lazy {
        GymRepositoryImpl(database.gymDao())
    }

    val favoritesRepository: FavoritesRepository by lazy {
        FavoritesRepositoryImpl(database.favoriteDao())
    }

    val userPreferences: UserPreferences by lazy {
        UserPreferences(context)
    }

    val preferencesRepository: PreferencesRepository by lazy {
        PreferencesRepositoryImpl(userPreferences)
    }

    val cityDataProvider = CityDataProvider
}

object AppContainerProvider {
    @Volatile
    private var INSTANCE: AppContainer? = null

    fun getContainer(context: Context): AppContainer {
        return INSTANCE ?: synchronized(this) {
            INSTANCE ?: AppContainer(context.applicationContext).also { INSTANCE = it }
        }
    }
}
