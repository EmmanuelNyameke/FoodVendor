package com.app.foodvendor.domain.usecase

import com.app.foodvendor.domain.model.Order
import com.app.foodvendor.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveOrdersUseCase @Inject constructor(private val repository: OrderRepository) {
    // Start observing the vendor's orders
    operator fun invoke(vendorId: Long): Flow<List<Order>> {
        return repository.observeOrders(vendorId)
    }
}