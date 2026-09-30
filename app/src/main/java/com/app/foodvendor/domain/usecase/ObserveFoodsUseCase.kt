package com.app.foodvendor.domain.usecase

import com.app.foodvendor.domain.model.Food
import com.app.foodvendor.domain.repository.FoodRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveFoodsUseCase @Inject constructor(private val repository: FoodRepository) {
    operator fun invoke(vendorId: Long): Flow<List<Food>> {
        return repository.observeFoods(vendorId)
    }
}