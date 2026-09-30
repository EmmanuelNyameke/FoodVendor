package com.app.foodvendor.domain.model

data class OrderItem(
    // Unique order-item iD
    val id: Long,

    // ID of the order containing this item
    val orderId: Long,

    // ID of the original menu food
    val foodId: Long,

    // Name of the food
    val foodName: String,

    // Food category captured when the order was created
    val category: String,

    // Number of units ordered
    val quantity: Int,

    // Price of one unit
    val unitPrice: Double,

    // Total price for this item
    val subTotal: Double
)
