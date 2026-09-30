package com.app.foodvendor.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.app.foodvendor.data.local.entity.FoodEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FoodDao {

    // Observe all foods belonging to a vendor
    @Query("""SELECT * FROM foods WHERE vendorId = :vendorId ORDER BY name ASC""")
    fun observeFoods(vendorId: Long): Flow<List<FoodEntity>>

    // Finds one food belonging to a specific vendor
    @Query("""SELECT * FROM foods WHERE id = :foodId AND vendorId = :vendorId LIMIT 1""")
    suspend fun getFood(foodId: Long, vendorId: Long): FoodEntity?

    // Inserts a new food
    @Insert
    suspend fun insertFood(food: FoodEntity): Long

    // Updates an existing food
    @Update
    suspend fun updateFood(food: FoodEntity)

    @Query("""SELECT * FROM foods WHERE vendorId = :vendorId AND category = :category ORDER BY name ASC""")
    fun observeFoodsByCategory(vendorId: Long, category: String): Flow<List<FoodEntity>>

    // Changes availability without modifying the other food fields
    @Query("""UPDATE foods SET isAvailable = :isAvailable, updatedAt = :updatedAt WHERE id = :foodId AND vendorId = :vendorId""")
    suspend fun updateAvailability(foodId: Long, vendorId: Long, isAvailable: Boolean, updatedAt: Long)

    // Delete a food belonging to the vendor
    @Query("""DELETE FROM foods WHERE id = :foodId AND vendorId = :vendorId""")
    suspend fun deleteFood(foodId: Long, vendorId: Long)
}