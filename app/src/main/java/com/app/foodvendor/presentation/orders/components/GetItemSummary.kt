package com.app.foodvendor.presentation.orders.components

import com.app.foodvendor.domain.model.Order

fun getItemSummary(order: Order): String {
    if (order.items.isEmpty()) {
        return "No item details available"
    }

    val totalItems = order.items.sumOf {
        it.quantity
    }

    return if (order.items.size == 1) {
        "${order.items.first().foodName} x $totalItems"
    } else {
        "$totalItems.items"
    }
}