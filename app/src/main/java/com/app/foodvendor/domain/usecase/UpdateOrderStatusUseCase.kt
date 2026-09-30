package com.app.foodvendor.domain.usecase

import com.app.foodvendor.domain.repository.OrderRepository
import javax.inject.Inject

class UpdateOrderStatusUseCase @Inject constructor(private val repository: OrderRepository) {
    // Changes an order's status
    suspend operator fun invoke(orderId: Long, vendorId: Long, status: String) {
        repository.updateOrderStatus(orderId = orderId, vendorId = vendorId, status = status)
    }
}