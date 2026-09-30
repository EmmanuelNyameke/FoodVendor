package com.app.foodvendor.core.utils

fun formatFoodPrice(price: Double): String {
    return "GH₵ ${String.format("%.2f", price)}"
}