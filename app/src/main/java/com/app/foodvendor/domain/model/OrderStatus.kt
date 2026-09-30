package com.app.foodvendor.domain.model

// Represents the status of an order
enum class OrderStatus {
    PENDING, ACCEPTED, PREPARING, READY, COMPLETED, CANCELLED
}