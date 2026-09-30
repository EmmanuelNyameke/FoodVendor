package com.app.foodvendor.domain.model

data class Order(
    // Unique Order ID
    val id: Long,

    // Vendor who owns the order
    val vendorId: Long,

    // Customer who placed the order
    val customerName: String,

    // Total amount of the order
    val amount: Double,

    // Current status of the order
    val status: OrderStatus,

    // Time when the order was created
    val createdAt: Long,

    // Foods contained inside the order
    val items: List<OrderItem> = emptyList()
)
