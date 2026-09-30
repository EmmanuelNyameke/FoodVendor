package com.app.foodvendor.domain.model

data class AnalyticsUiState(
    // Currently selected reporting period
    val selectedPeriod: AnalyticsPeriod = AnalyticsPeriod.TODAY,

    // Whether analytics data is currently being loaded
    val isLoading: Boolean = true,

    // Total revenue during the selected period
    val totalRevenue: Double = 0.0,

    // Total number of orders during the selected period
    val totalOrders: Int = 0,

    // Number of completed orders
    val completedOrders: Int = 0,

    // Number of pending orders
    val pendingOrders: Int = 0,

    // Number of canceled orders
    val cancelledOrders: Int = 0,

    // Average amount spent per order
    val averageOrderValue: Double = 0.0,

    // Percentage of orders that were completed
    val completionRate: Int = 0,

    // Percentage of orders that were canceled
    val cancellationRate: Int = 0,

    // Revenue during the previous equivalent period
    val previousRevenue: Double = 0.0,

    // Orders during the previous equivalent period
    val previousOrders: Int = 0,

    // Daily/period chart data
    val revenuePoints: List<AnalyticsPoint> = emptyList(),

    // Number of orders represented by each chart point
    val orderPoints: List<AnalyticsPoint> = emptyList(),

    // Best-performing menu items
    val topFoods: List<FoodAnalyticsItem> = emptyList(),

    // Best-performing categories
    val topCategories: List<CategoryAnalyticsItem> = emptyList(),

    // Business observations generated from the data
    val insights: List<String> = emptyList()
)
