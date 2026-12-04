package com.gymfinder.canada.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "favorites",
    foreignKeys = [
        ForeignKey(
            entity = GymEntity::class,
            parentColumns = ["id"],
            childColumns = ["gymId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("gymId")
    ]
)
data class FavoriteEntity(
    @PrimaryKey
    val gymId: String,
    val createdAt: Long = System.currentTimeMillis()
)
