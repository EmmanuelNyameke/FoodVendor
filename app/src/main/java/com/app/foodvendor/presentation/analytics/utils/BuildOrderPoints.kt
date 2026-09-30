package com.app.foodvendor.presentation.analytics.utils

import com.app.foodvendor.domain.model.AnalyticsPeriod
import com.app.foodvendor.domain.model.AnalyticsPoint
import com.app.foodvendor.domain.model.Order

// Creates order-volume chart points
fun buildOrderPoints(
    orders: List<Order>,
    period: AnalyticsPeriod
): List<AnalyticsPoint> {
    val buckets = createBuckets(period)

    return buckets.map { bucket ->
        val count = orders.count {
            it.createdAt >= bucket.first && it.createdAt <= bucket.second
        }

        AnalyticsPoint(
            label = bucket.third,
            value = count.toDouble()
        )
    }
}