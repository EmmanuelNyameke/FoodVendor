package com.app.foodvendor.domain.model

data class HomeUiState(
    val isRestaurantOpen: Boolean = true,

    // Number of orders created today
    val todayOrders: Int = 0,

    // Number of orders that are still waiting for action
    val pendingOrders: Int = 0,

    // Number of orders completed today
    val completedOrders: Int = 0,

    // Revenue generated from completed orders today
    val todayRevenue: Double = 0.0,

    val totalMenuItems: Int = 0,

    val availableMenuItems: Int = 0,

    val unavailableMenuItems: Int = 0,

    val activeOrders: List<HomeOrderItem> = emptyList(),

    // Whether the screen is currently loading data
    val isLoading: Boolean = true
)