package com.app.foodvendor.presentation.analytics.utils

import android.icu.util.Calendar
import com.app.foodvendor.domain.model.AnalyticsPeriod
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Creates chart buckets according to the selected period
fun createBuckets(period: AnalyticsPeriod): List<Triple<Long, Long, String>> {
    val result = mutableListOf<Triple<Long, Long, String>>()
    val calendar = Calendar.getInstance()
    when (period) {
        AnalyticsPeriod.TODAY -> {
            for (hour in 0..23) {
                calendar.timeInMillis = System.currentTimeMillis()
                calendar.set(Calendar.HOUR_OF_DAY, hour)
                calendar.set(Calendar.MINUTE, 0)
                calendar.set(Calendar.SECOND, 0)
                calendar.set(Calendar.MILLISECOND, 0)
                val start = calendar.timeInMillis
                val end = start + 59 * 60 * 1000 + 59 * 1000 + 999
                result.add(Triple(start, end, String.format(Locale.getDefault(), "%02d:00", hour)))
            }
        }

        AnalyticsPeriod.WEEK -> {
            val formatter = SimpleDateFormat("EEE", Locale.getDefault())
            for (dayOffset in 6 downTo 0) {
                calendar.timeInMillis = System.currentTimeMillis()
                calendar.add(Calendar.DAY_OF_YEAR, -dayOffset)
                setStartOfDay(calendar)

                val start = calendar.timeInMillis
                calendar.add(Calendar.DAY_OF_YEAR, 1)
                val end = calendar.timeInMillis - 1

                result.add(Triple(start, end, formatter.format(Date(start))))
            }
        }

        AnalyticsPeriod.MONTH -> {
            val formatter = SimpleDateFormat("dd", Locale.getDefault())
            for (dayOffset in 29 downTo 0) {
                calendar.timeInMillis = System.currentTimeMillis()
                calendar.add(Calendar.DAY_OF_YEAR, -dayOffset)
                setStartOfDay(calendar)

                val start = calendar.timeInMillis
                calendar.add(Calendar.DAY_OF_YEAR, 1)
                val end = calendar.timeInMillis - 1
                result.add(Triple(start, end, formatter.format(Date(start))))
            }
        }

        AnalyticsPeriod.YEAR -> {
            val formatter = SimpleDateFormat("MMM", Locale.getDefault())
            for (monthOffset in 11 downTo 0) {
                calendar.timeInMillis = System.currentTimeMillis()
                calendar.set(Calendar.DAY_OF_MONTH, 1)
                calendar.add(Calendar.MONTH, monthOffset)
                calendar.set(Calendar.HOUR_OF_DAY, 0)
                calendar.set(Calendar.MINUTE, 0)
                calendar.set(Calendar.SECOND, 0)
                calendar.set(Calendar.MILLISECOND, 0)

                val start = calendar.timeInMillis
                calendar.add(Calendar.MONTH, 1)
                val end = calendar.timeInMillis - 1

                result.add(Triple(start, end, formatter.format(Date(start))))
            }
        }
    }
    return result
}