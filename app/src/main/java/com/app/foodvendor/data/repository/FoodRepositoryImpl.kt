package com.app.foodvendor.data.repository

import com.app.foodvendor.data.local.database.FoodDao
import com.app.foodvendor.data.local.entity.FoodEntity
import com.app.foodvendor.domain.model.Food
import com.app.foodvendor.domain.repository.FoodRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class FoodRepositoryImpl @Inject constructor(private val foodDao: FoodDao) : FoodRepository {
    // Observes the vendor's foods
    override fun observeFoods(vendorId: Long): Flow<List<Food>> {
        return foodDao.observeFoods(vendorId)
            .map { entities ->
                entities.map { entity ->
                    entity.toDomain()
                }
            }
    }

    // Inserts a new food into the Room database
    override suspend fun addFood(food: Food) {
        // Save the food permanently in Room
        foodDao.insertFood(food.toEntity())
    }

    // Updates an existing food
    override suspend fun updateFood(food: Food) {
        foodDao.updateFood(food.toEntity())
    }

    override suspend fun updateAvailability(
        foodId: Long,
        vendorId: Long,
        isAvailable: Boolean
    ) {
        foodDao.updateAvailability(
            foodId = foodId,
            vendorId = vendorId,
            isAvailable = isAvailable,
            updatedAt = System.currentTimeMillis()
        )
    }

    // Deletes food
    override suspend fun deleteFood(foodId: Long, vendorId: Long) {
        foodDao.deleteFood(foodId = foodId, vendorId = vendorId)
    }

    // Converts Room entity to domain model
    private fun FoodEntity.toDomain(): Food {
        return Food(
            id = id,
            vendorId = vendorId,
            name = name,
            description = description,
            category = category,
            price = price,
            imageUrl = imageUrl,
            isAvailable = isAvailable,
            preparationTimeMinutes = preparationTimeMinutes,
            createdAt = createdAt,
            updatedAt = updatedAt
        )
    }

    // Converts domain model to Room entity
    private fun Food.toEntity(): FoodEntity {
        return FoodEntity(
            id = id,
            vendorId = vendorId,
            name = name,
            description = description,
            category = category,
            price = price,
            imageUrl = imageUrl,
            isAvailable = isAvailable,
            preparationTimeMinutes = preparationTimeMinutes,
            createdAt = createdAt,
            updatedAt = updatedAt
        )
    }
}