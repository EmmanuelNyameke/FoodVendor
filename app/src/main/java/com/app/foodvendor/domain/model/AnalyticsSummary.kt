package com.app.foodvendor.domain.model

data class AnalyticsSummary(
    val todayOrders: Int = 0,
    val pendingOrders: Int = 0,
    val completedOrders: Int = 0,
    val todayRevenue: Double = 0.0
) {
    val completionRate: Int get() {
        if (todayOrders == 0) {
            return 0
        }
        return ((completedOrders.toDouble() / todayOrders) * 100).toInt()
    }
}
