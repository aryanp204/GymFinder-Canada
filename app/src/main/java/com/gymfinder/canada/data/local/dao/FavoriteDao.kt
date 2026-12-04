package com.gymfinder.canada.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.gymfinder.canada.data.local.entity.FavoriteEntity
import com.gymfinder.canada.data.local.entity.GymEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertFavorite(favorite: FavoriteEntity): Long

    @Query("DELETE FROM favorites WHERE gymId = :gymId")
    fun deleteFavoriteByGymId(gymId: String): Int

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE gymId = :gymId)")
    fun isFavorite(gymId: String): Flow<Boolean>

    @Query("SELECT gymId FROM favorites ORDER BY createdAt DESC")
    fun getAllFavoriteGymIds(): Flow<List<String>>

    @Query("""
        SELECT gyms.* FROM gyms
        INNER JOIN favorites ON gyms.id = favorites.gymId
        ORDER BY favorites.createdAt DESC
    """)
    fun getFavoriteGyms(): Flow<List<GymEntity>>

    @Query("SELECT COUNT(*) FROM favorites")
    fun getFavoriteCount(): Flow<Int>
}
