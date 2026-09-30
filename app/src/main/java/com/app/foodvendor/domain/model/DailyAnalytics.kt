package com.app.foodvendor.domain.model

data class DailyAnalytics(
    val date: Long,
    val orderCount: Int,
    val revenue: Double
)
