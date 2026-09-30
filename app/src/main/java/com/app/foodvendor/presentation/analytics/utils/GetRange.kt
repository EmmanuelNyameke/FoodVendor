package com.app.foodvendor.presentation.analytics.utils

import com.app.foodvendor.domain.model.AnalyticsPeriod
import java.util.Calendar

// Returns the start and end timestamps for the selected period
fun getRange(now: Long, period: AnalyticsPeriod): Pair<Long, Long> {
    val calendar = Calendar.getInstance()
    calendar.timeInMillis = now
    return when (period) {
        AnalyticsPeriod.TODAY -> {
            calendar.set(Calendar.HOUR_OF_DAY, 0)
            calendar.set(Calendar.MINUTE, 0)
            calendar.set(Calendar.SECOND, 0)
            calendar.set(Calendar.MILLISECOND, 0)
            Pair(calendar.timeInMillis, now)
        }

        AnalyticsPeriod.WEEK -> {
            calendar.add(Calendar.DAY_OF_YEAR, -6)
            calendar.set(Calendar.HOUR_OF_DAY, 0)
            calendar.set(Calendar.MINUTE, 0)
            calendar.set(Calendar.SECOND, 0)
            calendar.set(Calendar.MILLISECOND, 0)
            Pair(calendar.timeInMillis, now)
        }

        AnalyticsPeriod.MONTH -> {
            calendar.add(Calendar.DAY_OF_YEAR, -29)
            calendar.set(Calendar.HOUR_OF_DAY, 0)
            calendar.set(Calendar.MINUTE, 0)
            calendar.set(Calendar.SECOND, 0)
            calendar.set(Calendar.MILLISECOND, 0)
            Pair(calendar.timeInMillis, now)
        }

        AnalyticsPeriod.YEAR -> {
            calendar.add(Calendar.MONTH, -11)
            calendar.set(Calendar.DAY_OF_MONTH, 1)
            calendar.set(Calendar.HOUR_OF_DAY, 0)
            calendar.set(Calendar.MINUTE, 0)
            calendar.set(Calendar.SECOND, 0)
            calendar.set(Calendar.MILLISECOND, 0)
            Pair(calendar.timeInMillis, now)
        }
    }
}