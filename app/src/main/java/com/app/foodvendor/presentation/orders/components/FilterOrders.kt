package com.app.foodvendor.presentation.orders.components

import com.app.foodvendor.domain.model.Order
import com.app.foodvendor.domain.model.OrderFilter
import com.app.foodvendor.domain.model.OrderStatus

fun filterOrders(orders: List<Order>, filter: OrderFilter): List<Order> {
    return when (filter) {
        OrderFilter.ALL -> orders
        OrderFilter.PENDING -> orders.filter { it.status == OrderStatus.PENDING }
        OrderFilter.ACTIVE -> orders.filter {
            it.status == OrderStatus.ACCEPTED || it.status == OrderStatus.PREPARING || it.status == OrderStatus.READY
        }
        OrderFilter.COMPLETED -> orders.filter {
            it.status == OrderStatus.COMPLETED || it.status == OrderStatus.CANCELLED
        }
    }
}