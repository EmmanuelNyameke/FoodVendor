// Defines the database entity package
package com.app.foodvendor.data.local.entity

// Imports Room's Entity annotation
import androidx.room.Entity
import androidx.room.PrimaryKey

// Marks this class as a Room database table
@Entity(tableName = "vendors")
data class VendorEntity(
    // Stores the unique local ID of the vendor
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    // Stores the vendor's business name
    val businessName: String,

    // Store's the vendor's email address
    val email: String,

    // Stores the locally hashed password
    val passwordHash: String,

    // Stores whether the vendor account is currently active
    val isActive: Boolean = true,

    // Stores whether the business is currently open
    val isOpen: Boolean = true
)
