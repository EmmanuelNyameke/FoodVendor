package com.app.foodvendor.presentation.analytics.utils

import android.icu.util.Calendar

// Resets a Calendar instance to midnight
fun setStartOfDay(calendar: Calendar) {
    calendar.set(Calendar.HOUR_OF_DAY, 0)
    calendar.set(Calendar.MINUTE, 0)
    calendar.set(Calendar.SECOND, 0)
    calendar.set(Calendar.MILLISECOND, 0)
}