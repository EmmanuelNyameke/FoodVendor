package com.app.foodvendor.core.utils

import java.text.NumberFormat
import java.util.Locale

fun formatCurrency(
    amount: Double
): String {

    val formatter =
        NumberFormat.getNumberInstance(
            Locale.US
        )

    formatter.minimumFractionDigits = 2
    formatter.maximumFractionDigits = 2

    return "GH₵ ${formatter.format(amount)}"
}