package com.app.foodvendor.presentation.analytics.utils

import com.app.foodvendor.domain.model.FoodAnalyticsItem
import java.util.Locale
import kotlin.math.roundToInt

// Generate simple business observations from actual data
fun buildInsights(
    totalRevenue: Double,
    previousRevenue: Double,
    totalOrders: Int,
    previousOrders: Int,
    averageOrderValue: Double,
    completionRate: Int,
    cancellationRate: Int,
    topFoods: List<FoodAnalyticsItem>
): List<String> {
    val result = mutableListOf<String>()

    if (previousRevenue > 0.0) {
        val change = ((totalRevenue - previousRevenue) / previousRevenue * 100)
        result.add("Revenue changed by ${change.roundToInt()}% compared with the previous period.")
    } else if (totalRevenue > 0.0) {
        result.add("Your business generated revenue during this period.")
    }

    if (previousOrders > 0) {
        val orderChange = ((totalOrders - previousOrders).toDouble() / previousOrders.toDouble() * 100)

        result.add("Order volume changed by ${orderChange.roundToInt()}% compared with the previous period.")
    }

    if (averageOrderValue > 0.0) {
        result.add("Your average completed order value is ${String.format(Locale.getDefault(), "%.2f", averageOrderValue)}.")
    }

    if (completionRate >= 80) {
        result.add("Order completion is currently strong at $completionRate%.")
    }

    if (cancellationRate >= 10) {
        result.add("Cancellations account for $cancellationRate% of orders.")
    }

    if (topFoods.isNotEmpty()) {
        result.add("${topFoods.first().name} is your highest-revenue menu item in this period.")
    }

    if (result.isEmpty()) {
        result.add("More order activity is needed to generate business insights.")
    }
    return result.take(5)
}