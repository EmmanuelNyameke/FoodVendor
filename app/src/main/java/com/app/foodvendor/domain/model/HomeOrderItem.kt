package com.app.foodvendor.domain.model

data class HomeOrderItem(
    // Database ID of the order
    val id: Long,

    // Name of the customer who placed the order
    val customerName: String,

    // Total amount of the order
    val amount: Double,

    // Current order status
    val status: OrderStatus,

    // Time at which the order was created
    val createdAt: Long
)
