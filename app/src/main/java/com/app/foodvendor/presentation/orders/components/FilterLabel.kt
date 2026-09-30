package com.app.foodvendor.presentation.orders.components

import com.app.foodvendor.domain.model.OrderFilter

fun filterLabel(filter: OrderFilter): String {
    return when (filter) {
        OrderFilter.ALL -> "ALL"
        OrderFilter.PENDING -> "Pending"
        OrderFilter.ACTIVE -> "Active"
        OrderFilter.COMPLETED -> "Completed"
    }
}