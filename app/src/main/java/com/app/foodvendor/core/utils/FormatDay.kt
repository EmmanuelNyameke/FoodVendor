package com.app.foodvendor.core.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatDay(timeStamp: Long): String {
    return SimpleDateFormat("EEE", Locale.getDefault()).format(Date(timeStamp))
}