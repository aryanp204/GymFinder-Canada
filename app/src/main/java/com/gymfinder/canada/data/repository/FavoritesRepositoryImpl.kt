package com.gymfinder.canada.data.repository

import com.gymfinder.canada.data.local.dao.FavoriteDao
import com.gymfinder.canada.data.local.entity.FavoriteEntity
import com.gymfinder.canada.data.mapper.toDomainList
import com.gymfinder.canada.domain.model.Gym
import com.gymfinder.canada.domain.repository.FavoritesRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

class FavoritesRepositoryImpl(
    private val favoriteDao: FavoriteDao
) : FavoritesRepository {

    override fun isFavorite(gymId: String): Flow<Boolean> {
        return favoriteDao.isFavorite(gymId)
    }

    override fun getAllFavoriteGymIds(): Flow<List<String>> {
        return favoriteDao.getAllFavoriteGymIds()
    }

    override fun getFavoriteGyms(): Flow<List<Gym>> {
        return favoriteDao.getFavoriteGyms().map { it.toDomainList() }
    }

    override suspend fun addFavorite(gymId: String) {
        withContext(Dispatchers.IO) {
            favoriteDao.insertFavorite(FavoriteEntity(gymId = gymId))
        }
    }

    override suspend fun removeFavorite(gymId: String) {
        withContext(Dispatchers.IO) {
            favoriteDao.deleteFavoriteByGymId(gymId)
        }
    }

    override suspend fun toggleFavorite(gymId: String) {
        withContext(Dispatchers.IO) {
            val currentlyFav = favoriteDao.isFavorite(gymId).first()
            if (currentlyFav) {
                favoriteDao.deleteFavoriteByGymId(gymId)
            } else {
                favoriteDao.insertFavorite(FavoriteEntity(gymId = gymId))
            }
        }
    }
}
