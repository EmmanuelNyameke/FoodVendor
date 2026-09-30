package com.app.foodvendor.data.repository

import com.app.foodvendor.data.local.database.OrderDao
import com.app.foodvendor.data.local.entity.OrderEntity
import com.app.foodvendor.data.local.entity.OrderItemEntity
import com.app.foodvendor.domain.model.Order
import com.app.foodvendor.domain.model.OrderItem
import com.app.foodvendor.domain.model.OrderStatus
import com.app.foodvendor.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class OrderRepositoryImpl @Inject constructor(private val orderDao: OrderDao): OrderRepository {
    // Observes all orders for a vendor
    override fun observeOrders(vendorId: Long): Flow<List<Order>> {
        return orderDao
            .observeOrders(vendorId)
            .map { orderEntities ->
                orderEntities.map { entity ->
                    entity.toDomain()
                }
            }
    }

    // Observes orders filtered by status
    override fun observeOrdersByStatus(
        vendorId: Long,
        status: String
    ): Flow<List<Order>> {
        return orderDao
            .observeOrdersByStatus(vendorId = vendorId, status = status)
            .map { orderEntities ->
                orderEntities.map { entity ->
                    entity.toDomain()
                }
            }
    }

    // Gets a complete order including its food items
    override suspend fun getOrder(
        orderId: Long,
        vendorId: Long
    ): Order? {
        // Find the main order
        val orderEntity = orderDao.getOrder(orderId = orderId, vendorId = vendorId) ?: return null

        // Find all foods belonging to this order
        val itemEntities = orderDao.getOrderItems(orderId = orderId)

        // Convert everything into domain models
        return orderEntity.toDomain(
            items = itemEntities.map { item -> item.toDomain() }
        )
    }


    // Changes an order's status
    override suspend fun updateOrderStatus(
        orderId: Long,
        vendorId: Long,
        status: String
    ) {
        orderDao.updateOrderStatus(orderId = orderId, vendorId = vendorId, status = status)
    }

    // Saves an order and all of its items
    override suspend fun insertOrder(order: Order) {
        // First save the main order
        val generatedOrderById = orderDao.insertOrder(
            OrderEntity(
                id = 0,
                vendorId = order.vendorId,
                customerName = order.customerName,
                amount = order.amount,
                status = order.status.name,
                createdAt = order.createdAt
            )
        )

        // Stop here if the order has no items
        if (order.items.isEmpty()) {
            return
        }

        // Create database entities for all food items
        val itemEntities = order.items.map { item ->
            OrderItemEntity(
                id = 0,
                orderId = generatedOrderById,
                foodId = item.foodId,
                foodName = item.foodName,
                category = item.category,
                quantity = item.quantity,
                unitPrice = item.unitPrice,
                subTotal = item.subTotal
            )
        }

        // Save all order items
        orderDao.insertOrderItems(itemEntities)
    }

    // Converts a Room OrderEntity into a domain order
    private fun OrderEntity.toDomain(items: List<OrderItem> = emptyList()): Order {
        // Convert the database string into our enum
        val orderStatus = try {
            OrderStatus.valueOf(status)
        } catch (exception: IllegalArgumentException) {
            OrderStatus.PENDING
        }

        return Order(
            id = id,
            vendorId = vendorId,
            customerName = customerName,
            amount = amount,
            status = orderStatus,
            createdAt = createdAt,
            items = items
        )
    }

    // Convert a Room OrderItemEntity into a domain OrderItem
    private fun OrderItemEntity.toDomain(): OrderItem {
        return OrderItem(
            id = id,
            orderId = orderId,
            foodId = foodId,
            foodName = foodName,
            category = category,
            quantity = quantity,
            unitPrice = unitPrice,
            subTotal = subTotal
        )
    }
}