package com.app.foodvendor.domain.usecase

import com.app.foodvendor.domain.model.Food
import com.app.foodvendor.domain.repository.FoodRepository
import javax.inject.Inject

class UpdateFoodUseCase @Inject constructor(private val repository: FoodRepository) {
    // Executes the update
    suspend operator fun invoke(food: Food) {
        repository.updateFood(food)
    }
}