package com.app.foodvendor.domain.repository

import com.app.foodvendor.domain.model.Food
import kotlinx.coroutines.flow.Flow

interface FoodRepository {
    // Observes all foods belonging to a particular vendor
    fun observeFoods(vendorId: Long): Flow<List<Food>>

    // Adds a new food to the vendor's menu
    suspend fun addFood(food: Food)

    // Updates an existing food
    suspend fun updateFood(food: Food)

    // Changes whether food is available for ordering
    suspend fun updateAvailability(foodId: Long, vendorId: Long, isAvailable: Boolean)

    // Deletes a food belonging to a vendor
    suspend fun deleteFood(foodId: Long, vendorId: Long)
}