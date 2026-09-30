package com.app.foodvendor.presentation.analytics.utils

import com.app.foodvendor.domain.model.FoodAnalyticsItem
import com.app.foodvendor.domain.model.Order

fun buildTopFoods(orders: List<Order>): List<FoodAnalyticsItem> {
    return orders.flatMap { it.items }
        .groupBy { it.foodName }
        .map { (foodName, items) -> FoodAnalyticsItem(
            name = foodName,
            orders = items.sumOf { it.quantity },
            revenue = items.sumOf { it.subTotal }
        ) }
        .sortedByDescending { it.revenue }
        .take(5)
}