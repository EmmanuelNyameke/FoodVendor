package com.app.foodvendor.domain.repository

import com.app.foodvendor.domain.model.Order
import kotlinx.coroutines.flow.Flow

interface OrderRepository {
    // Observes every order belonging to a vendor
    fun observeOrders(vendorId: Long): Flow<List<Order>>

    // Observes orders with a particular status
    fun observeOrdersByStatus(vendorId: Long, status: String): Flow<List<Order>>

    // Gets oe order and all of its food items
    suspend fun getOrder(orderId: Long, vendorId: Long): Order?

    // Changes the status of an order
    suspend fun updateOrderStatus(orderId: Long, vendorId: Long, status: String)

    // Saves an order and its items
    suspend fun insertOrder(order: Order)
}