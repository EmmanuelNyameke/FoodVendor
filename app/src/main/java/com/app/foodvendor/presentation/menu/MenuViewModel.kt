package com.app.foodvendor.presentation.menu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.foodvendor.domain.model.Food
import com.app.foodvendor.domain.model.MenuFilter
import com.app.foodvendor.domain.model.MenuUiState
import com.app.foodvendor.domain.usecase.DeleteFoodUseCase
import com.app.foodvendor.domain.usecase.ObserveFoodsUseCase
import com.app.foodvendor.domain.usecase.UpdateFoodAvailabilityUseCase
import com.app.foodvendor.domain.usecase.UpdateFoodUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MenuViewModel @Inject constructor(
    private val observeFoodsUseCase: ObserveFoodsUseCase,
    private val updateFoodAvailabilityUseCase: UpdateFoodAvailabilityUseCase,
    private val updateFoodUseCase: UpdateFoodUseCase,
    private val deleteFoodUseCase: DeleteFoodUseCase
): ViewModel() {
    // Internal mutable state
    private val _uiState = MutableStateFlow(MenuUiState())

    // Public read-only state consumed by Compose
    val uiState: StateFlow<MenuUiState> = _uiState.asStateFlow()

    // Keeps track of the vendor currently being observed
    private var currentVendorId: Long? = null

    // Starts observing foods belonging to the logged-in vendor
    fun startObserving(vendorId: Long) {
        // Prevents multiple collectors for the same vendor
        if (currentVendorId == vendorId) {
            return
        }

        // Remember the vendor currently being observed
        currentVendorId = vendorId

        // Start collecting the Room Flow
        viewModelScope.launch {
            observeFoodsUseCase(vendorId)
                .collect { foodList ->
                    // Update the state with the latest Room data
                    val updatedState = _uiState.value.copy(
                        foods = foodList,
                        isLoading = false
                    )
                    _uiState.value = updatedState
                    // Re-apply the currently selected search/filter settings whenever Room changes
                    applyFilters()
                }
        }
    }

    // Updates the search query
    fun onSearchQueryChange(query: String) {
        // Save the new search text
        _uiState.value = _uiState.value.copy(searchQuery = query)
        // Recalculate the displayed food list
        applyFilters()
    }

    // Changes the availability filter
    fun selectFilter(filter: MenuFilter) {
        // Save the selected filter
        _uiState.value = _uiState.value.copy(selectedFilter = filter)

        // Recalculate the displayed food list
        applyFilters()
    }

    // Selects a category
    fun selectCategory(category: String?) {
        // Save the selected category
        _uiState.value = _uiState.value.copy(selectedCategory = category)

        // Recalculate the displayed food list
        applyFilters()
    }

    // Changes whether food is currently available
    fun updateAvailability(foodId: Long, vendorId: Long, isAvailable: Boolean) {
        // Database operations must run inside a coroutine
        viewModelScope.launch {
            // Update the food through the domain use case
            updateFoodAvailabilityUseCase(
                foodId = foodId,
                vendorId = vendorId,
                isAvailable = isAvailable
            )
        }
    }

    // Updates an entire food item
    fun updateFood(food: Food) {
        viewModelScope.launch {
            updateFoodUseCase(food)
        }
    }

    // Deletes a food item
    fun deleteFood(foodId: Long, vendorId: Long) {
        viewModelScope.launch {
            deleteFoodUseCase(foodId = foodId, vendorId = vendorId)
        }
    }

    // Applies search, availability and category filters
    private fun applyFilters() {
        // Read the current state
        val state = _uiState.value

        // Start with the complete food list
        var result = state.foods

        // Apply search filtering
        if (state.searchQuery.isNotBlank()) {
            // Normalize the search query
            val query = state.searchQuery.trim()

            // Match the food name or category
            result = result.filter { food ->
                food.name.contains(
                    other = query,
                    ignoreCase = true
                ) || food.category.contains(
                    other = query,
                    ignoreCase = true
                )
            }
        }

        // Apply availability filtering
        result = when (state.selectedFilter) {
            // Keep every food item
            MenuFilter.ALL -> result

            // Keep only available foods
            MenuFilter.AVAILABLE -> {
                result.filter { it.isAvailable }
            }

            // Keep only unavailable foods
            MenuFilter.UNAVAILABLE -> {
                result.filter { !it.isAvailable }
            }
        }

        // Apply category filtering
        if (state.selectedCategory != null) {
            result = result.filter { food ->
                food.category.equals(
                    other = state.selectedCategory,
                    ignoreCase = true
                )
            }
        }

        // Update only the filtered list
        _uiState.value = state.copy(filteredFoods = result)
    }
}