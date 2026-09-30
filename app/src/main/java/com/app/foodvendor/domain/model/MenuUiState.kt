package com.app.foodvendor.domain.model

data class MenuUiState(
    // Complete list of foods loaded from Room
    val foods: List<Food> = emptyList(),

    // Foods remaining after search and filter operations
    val filteredFoods: List<Food> = emptyList(),

    // Text entered into the search field
    val searchQuery: String = "",

    // Currently selected availability filter
    val selectedFilter: MenuFilter = MenuFilter.ALL,

    // Currently selected category
    val selectedCategory: String? = null,

    // Indicates whether the menu is currently loading
    val isLoading: Boolean = true
) {
    // Total number of food items
    val totalItems: Int get() = foods.size

    // Number of currently available food items
    val availableItems: Int get() = foods.count { it.isAvailable }

    // Number of currently unavailable food items
    val unavailableItems: Int get() = foods.count { !it.isAvailable }

    // Returns all unique categories
    val categories: List<String> get() = foods
        .map { it.category.trim() }
        .filter { it.isNotEmpty() }
        .distinct()
        .sorted()
}