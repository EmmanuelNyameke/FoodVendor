package com.app.foodvendor.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "foods")
data class FoodEntity(
    // Local database ID
    // Room generates this value automatically using the PrimaryKey annotation
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    // ID of the vendor who owns this food
    val vendorId: Long,

    // Name displayed to customers
    val name: String,

    // Description of food
    val description: String,

    // Food category
    val category: String,

    // Selling price
    val price: Double,

    // Optional local or remote image location
    val imageUrl: String? = null,

    // Whether customers can currently order this food
    val isAvailable: Boolean = true,

    // Estimated preparation time in minutes
    val preparationTimeMinutes: Int? = null,

    // Time at which food was created
    val createdAt: Long = System.currentTimeMillis(),

    // Time at which the food was last modified
    val updatedAt: Long = System.currentTimeMillis()
)
