package com.gymfinder.canada.domain.repository

import com.gymfinder.canada.domain.model.Gym
import kotlinx.coroutines.flow.Flow

interface FavoritesRepository {
    fun isFavorite(gymId: String): Flow<Boolean>
    fun getAllFavoriteGymIds(): Flow<List<String>>
    fun getFavoriteGyms(): Flow<List<Gym>>
    suspend fun addFavorite(gymId: String)
    suspend fun removeFavorite(gymId: String)
    suspend fun toggleFavorite(gymId: String)
}
