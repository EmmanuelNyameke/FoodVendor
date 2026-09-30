package com.app.foodvendor.presentation.analytics.utils

import com.app.foodvendor.domain.model.AnalyticsPeriod

// Calculates the previous period for comparison
fun getPreviousRange(
    currentRange: Pair<Long, Long>,
    period: AnalyticsPeriod
): Pair<Long, Long> {
    val duration = currentRange.second - currentRange.first

    return Pair(
        currentRange.first - duration - 1,
        currentRange.first - 1
    )
}