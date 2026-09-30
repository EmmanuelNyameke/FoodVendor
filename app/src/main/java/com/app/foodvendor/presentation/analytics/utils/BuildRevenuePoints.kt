package com.app.foodvendor.presentation.analytics.utils

import com.app.foodvendor.domain.model.AnalyticsPeriod
import com.app.foodvendor.domain.model.AnalyticsPoint
import com.app.foodvendor.domain.model.Order
import com.app.foodvendor.domain.model.OrderStatus

// Creates revenue chart points
fun buildRevenuePoints(
    orders: List<Order>,
    period: AnalyticsPeriod
): List<AnalyticsPoint> {
    val buckets = createBuckets(period)
    return buckets.map { bucket ->
        val revenue = orders.filter {
            it.status == OrderStatus.COMPLETED && it.createdAt >= bucket.first && it.createdAt <= bucket.second
        }.sumOf {
            it.amount
        }

        AnalyticsPoint(
            label = bucket.third,
            value = revenue
        )
    }
}