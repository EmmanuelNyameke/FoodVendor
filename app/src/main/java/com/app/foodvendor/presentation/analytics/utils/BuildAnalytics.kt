package com.app.foodvendor.presentation.analytics.utils

import com.app.foodvendor.domain.model.AnalyticsPeriod
import com.app.foodvendor.domain.model.AnalyticsUiState
import com.app.foodvendor.domain.model.Food
import com.app.foodvendor.domain.model.Order
import com.app.foodvendor.domain.model.OrderStatus
import kotlin.collections.filter
import kotlin.math.roundToInt

// Builds all analytics from locally stored data
fun buildAnalytics(
    orders: List<Order>,
    foods: List<Food>,
    period: AnalyticsPeriod
): AnalyticsUiState {
    val now = System.currentTimeMillis()
    val currentRange = getRange(now = now, period = period)
    val previousRange = getPreviousRange(currentRange = currentRange, period = period)
    val currentOrders = orders.filter { it.createdAt in currentRange.first..currentRange.second }
    val previousOrders = orders.filter { it.createdAt in previousRange.first..previousRange.second }
    val completedOrders = currentOrders.count { it.status == OrderStatus.COMPLETED }
    val pendingOrders = currentOrders.count { it.status == OrderStatus.PENDING }
    val cancelledOrders = currentOrders.count { it.status == OrderStatus.CANCELLED }
    val totalRevenue = currentOrders.filter { it.status == OrderStatus.COMPLETED }.sumOf { it.amount }
    val previousRevenue = previousOrders.filter { it.status == OrderStatus.COMPLETED }.sumOf { it.amount }
    val averageOrderValue = if (completedOrders == 0) {
        0.0
    } else {
        totalRevenue / completedOrders
    }
    val completionRate = if (currentOrders.isEmpty()) {
        0
    } else {
        (completedOrders.toDouble() / currentOrders.size.toDouble() * 100).roundToInt()
    }
    val cancellationRate = if (currentOrders.isEmpty()) {
        0
    } else {
        (cancelledOrders.toDouble() / currentOrders.size.toDouble() * 100).roundToInt()
    }
    val revenuePoints = buildRevenuePoints(orders = currentOrders, period = period)
    val orderPoints = buildOrderPoints(orders = currentOrders, period = period)
    val topFoods = buildTopFoods(currentOrders)
    val topCategories = buildTopCategories(currentOrders = currentOrders)
    val insights = buildInsights(
        totalRevenue = totalRevenue,
        previousRevenue = previousRevenue,
        totalOrders = currentOrders.size,
        previousOrders = previousOrders.size,
        averageOrderValue = averageOrderValue,
        completionRate = completionRate,
        cancellationRate = cancellationRate,
        topFoods = topFoods
    )
    return AnalyticsUiState(
        selectedPeriod = period,
        isLoading = false,
        totalRevenue = totalRevenue,
        totalOrders = currentOrders.size,
        completedOrders = completedOrders,
        pendingOrders = pendingOrders,
        cancelledOrders = cancelledOrders,
        averageOrderValue = averageOrderValue,
        completionRate = completionRate,
        cancellationRate = cancellationRate,
        previousRevenue = previousRevenue,
        previousOrders = previousOrders.size,
        revenuePoints = revenuePoints,
        orderPoints = orderPoints,
        topFoods = topFoods,
        topCategories = topCategories,
        insights = insights
    )
}