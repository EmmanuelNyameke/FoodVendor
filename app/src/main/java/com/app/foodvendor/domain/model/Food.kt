package com.app.foodvendor.domain.model

data class Food(
    // Food ID
    val id: Long,

    // Vendor who owns the food
    val vendorId: Long,

    // Food name
    val name: String,

    // Food description
    val description: String,

    // Food category
    val category: String,

    // Food price
    val price: Double,

    // Image location
    val imageUrl: String?,

    // Whether the food is available
    val isAvailable: Boolean,

    // Estimated preparation time
    val preparationTimeMinutes: Int?,

    // Creation Timestamp
    val createdAt: Long,

    // Last update timestamp
    val updatedAt: Long
)
