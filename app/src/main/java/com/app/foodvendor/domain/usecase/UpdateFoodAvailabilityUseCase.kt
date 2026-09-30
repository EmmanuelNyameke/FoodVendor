package com.app.foodvendor.domain.usecase

import com.app.foodvendor.domain.repository.FoodRepository
import javax.inject.Inject

class UpdateFoodAvailabilityUseCase @Inject constructor(private val repository: FoodRepository) {
    suspend operator fun invoke(foodId: Long, vendorId: Long, isAvailable: Boolean) {
        repository.updateAvailability(
            foodId = foodId,
            vendorId = vendorId,
            isAvailable = isAvailable
        )
    }
}