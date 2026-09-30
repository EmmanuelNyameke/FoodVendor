package com.app.foodvendor.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "order_items")
data class OrderItemEntity(
    // Unique ID for this order item
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    // ID of the order this item belongs to
    val orderId: Long,

    // ID of the food that was ordered
    val foodId: Long,

    // Name of the food at the time the order was placed
    val foodName: String,

    // Category of the food at the time the order was created
    val category: String,

    // Number of units ordered
    val quantity: Int,

    // Price of one unit when the order was placed
    val unitPrice: Double,

    // Total price for this particular item
    val subTotal: Double
)
