package com.app.foodvendor.core.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

// Converts the timestamp into a readable time
fun formatOrderTime(timeStamp: Long): String {
    val formatter = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())

    return formatter.format(Date(timeStamp))
}