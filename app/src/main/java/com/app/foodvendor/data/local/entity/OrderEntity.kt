package com.app.foodvendor.data.local.entity

// Imports Room's Entity annotation
import androidx.room.Entity

// Imports Room's PrimaryKey annotation
import androidx.room.PrimaryKey

// Marks this class as an Order database table
@Entity(tableName = "orders")
data class OrderEntity(
    // Unique ID for the order
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    // ID of the owner who owns this order
    val vendorId: Long,

    // Name of the customer
    val customerName: String,

    // Total amount of the order
    val amount: Double,

    // Current order status
    val status: String,

    // Time the order was created
    val createdAt: Long = System.currentTimeMillis()
)
