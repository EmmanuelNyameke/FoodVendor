package com.app.foodvendor.domain.usecase

import com.app.foodvendor.domain.repository.FoodRepository
import javax.inject.Inject

class DeleteFoodUseCase @Inject constructor(private val repository: FoodRepository) {
    // Executes the deletion
    suspend operator fun invoke(foodId: Long, vendorId: Long) {
        repository.deleteFood(foodId = foodId, vendorId = vendorId)
    }
}