package com.app.foodvendor.domain.model

enum class MenuFilter(val label: String) {
    // Display every food item
    ALL("ALL"),

    // Display only currently available food
    AVAILABLE("Available"),

    // Display only unavailable food
    UNAVAILABLE("Unavailable")
}