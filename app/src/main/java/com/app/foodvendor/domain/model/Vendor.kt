package com.app.foodvendor.domain.model

// Represents a vendor in the business/domain layer
data class Vendor(
    // Unique vendor identifier
    val id: Long,

    // Vendor's business name
    val businessName: String,

    // Vendor's email address
    val email: String
)
