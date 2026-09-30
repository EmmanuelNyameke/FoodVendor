package com.app.foodvendor.presentation.orders.components

import com.app.foodvendor.domain.model.OrderStatus

fun getNextActionText(status: OrderStatus): String {
    return when (status) {
        OrderStatus.PENDING -> "Accept"
        OrderStatus.ACCEPTED -> "Start preparing"
        OrderStatus.PREPARING -> "Mark ready"
        OrderStatus.READY -> "Complete"
        OrderStatus.COMPLETED, OrderStatus.CANCELLED -> "Done"
    }
}