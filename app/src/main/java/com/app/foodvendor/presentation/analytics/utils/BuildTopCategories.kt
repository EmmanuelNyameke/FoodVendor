package com.app.foodvendor.presentation.analytics.utils

import com.app.foodvendor.domain.model.CategoryAnalyticsItem
import com.app.foodvendor.domain.model.Food
import com.app.foodvendor.domain.model.Order

fun buildTopCategories(
    currentOrders: List<Order>
): List<CategoryAnalyticsItem> {
    return currentOrders.flatMap { order -> order.items }
        .groupBy { item -> item.category }
        .filterKeys { category -> category.isNotBlank() }
        .map { (category, items)  ->
            CategoryAnalyticsItem(
                category = category,
                orders = items.sumOf { item -> item.quantity },
                revenue = items.sumOf { item -> item.subTotal }
            )
        }.sortedByDescending { item ->
            item.revenue
        }.take(5)
}