package com.app.foodvendor.domain.usecase

import com.app.foodvendor.domain.model.Food
import com.app.foodvendor.domain.repository.FoodRepository
import javax.inject.Inject

class AddFoodUseCase @Inject constructor(private val repository: FoodRepository) {
    // Adds the supplied food to the vendor's menu
    suspend operator fun invoke(food: Food) {
        repository.addFood(food)
    }
}