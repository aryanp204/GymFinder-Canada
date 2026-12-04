package com.gymfinder.canada

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.gymfinder.canada.data.local.database.GymDatabase
import com.gymfinder.canada.data.local.database.MIGRATION_1_2
import com.gymfinder.canada.data.local.entity.FavoriteEntity
import com.gymfinder.canada.data.local.entity.GymEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GymDatabaseMigrationTest {

    private lateinit var db: GymDatabase

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, GymDatabase::class.java)
            .addMigrations(MIGRATION_1_2)
            .build()
    }

    @After
    fun closeDb() {
        db.close()
    }

    @Test
    fun favoriteDao_insertAndQueryFavorites_succeeds() = runBlocking {
        val gym = GymEntity(
            id = "test_gym_1",
            name = "Test Gym",
            cityId = "city_toronto",
            cityName = "Toronto",
            province = "Ontario",
            address = "123 Test St",
            description = "Test description",
            monthlyPrice = 39.99,
            annualPrice = 399.99,
            joiningFee = 0.0,
            rating = 4.8,
            reviewCount = 10,
            openingHours = "24/7",
            isOpen24Hours = true,
            hasParking = true,
            hasSwimmingPool = false,
            hasSauna = false,
            hasPersonalTraining = true,
            hasGroupClasses = false,
            hasWiFi = true,
            hasShowers = true,
            isWomenOnly = false,
            category = "General Fitness",
            imageReference = "ic_gym_ironpeak",
            phone = "(416) 555-0100",
            email = "test@example.com",
            isFeatured = false,
            createdAt = System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis()
        )

        db.gymDao().insertGym(gym)
        db.favoriteDao().insertFavorite(FavoriteEntity(gymId = gym.id))

        val isFav = db.favoriteDao().isFavorite(gym.id).first()
        assertTrue(isFav)

        val favGyms = db.favoriteDao().getFavoriteGyms().first()
        assertEquals(1, favGyms.size)
        assertEquals("Test Gym", favGyms[0].name)
    }

    @Test
    fun gymDao_crudOperations_workCorrectly() = runBlocking {
        val gym = GymEntity(
            id = "crud_gym_1",
            name = "Original Name",
            cityId = "city_toronto",
            cityName = "Toronto",
            province = "Ontario",
            address = "100 Main St",
            description = "Original Desc",
            monthlyPrice = 29.99,
            annualPrice = 299.99,
            joiningFee = 0.0,
            rating = 4.5,
            reviewCount = 5,
            openingHours = "24/7",
            isOpen24Hours = true,
            hasParking = true,
            hasSwimmingPool = false,
            hasSauna = false,
            hasPersonalTraining = true,
            hasGroupClasses = false,
            hasWiFi = true,
            hasShowers = true,
            isWomenOnly = false,
            category = "General Fitness",
            imageReference = "ic_gym_ironpeak",
            phone = "(416) 555-0199",
            email = "crud@example.com",
            isFeatured = false,
            createdAt = System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis()
        )

        // 1. Create
        db.gymDao().insertGym(gym)

        // 2. Read
        var retrieved = db.gymDao().getGymById(gym.id).first()
        assertEquals("Original Name", retrieved?.name)

        // 3. Update
        val updatedGym = gym.copy(name = "Updated Name", monthlyPrice = 35.99)
        db.gymDao().updateGym(updatedGym)

        retrieved = db.gymDao().getGymById(gym.id).first()
        assertEquals("Updated Name", retrieved?.name)
        assertEquals(35.99, retrieved?.monthlyPrice ?: 0.0, 0.01)

        // 4. Delete
        db.gymDao().deleteGymById(gym.id)
        retrieved = db.gymDao().getGymById(gym.id).first()
        assertEquals(null, retrieved)
    }
}
