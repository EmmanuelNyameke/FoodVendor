package com.app.foodvendor.presentation.menu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.foodvendor.domain.model.Food
import com.app.foodvendor.domain.usecase.AddFoodUseCase
import com.app.foodvendor.domain.usecase.UpdateFoodUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

// ViewModel responsible for creating a new food item.
@HiltViewModel
class AddFoodViewModel @Inject constructor(
    private val addFoodUseCase: AddFoodUseCase,
    private val updateFoodUseCase: UpdateFoodUseCase
) : ViewModel() {

    // Food name entered by the vendor.
    private val _name = MutableStateFlow("")

    val name: StateFlow<String> = _name.asStateFlow()

    // Food description entered by the vendor.
    private val _description = MutableStateFlow("")

    val description: StateFlow<String> = _description.asStateFlow()

    // Food category.
    private val _category = MutableStateFlow("")

    val category: StateFlow<String> = _category.asStateFlow()

    // Food price stored as text while the vendor is typing.
    private val _price = MutableStateFlow("")

    val price: StateFlow<String> = _price.asStateFlow()

    // Preparation time in minutes. Also stored as text while typing.
    private val _preparationTime = MutableStateFlow("")

    val preparationTime: StateFlow<String> = _preparationTime.asStateFlow()

    // Local image URI/path.
    private val _imageUrl = MutableStateFlow("")

    val imageUrl: StateFlow<String> = _imageUrl.asStateFlow()

    // Whether customers can currently order the food.
    private val _isAvailable = MutableStateFlow(true)

    val isAvailable: StateFlow<Boolean> = _isAvailable.asStateFlow()

    // Indicates whether the food is currently being saved.
    private val _isSaving = MutableStateFlow(false)

    val isSaving: StateFlow<Boolean> = _isSaving.asStateFlow()

    // Validation/database error.
    private val _errorMessage = MutableStateFlow<String?>(null)

    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    // One-time successful-save event.
    private val _saveSuccessful = MutableStateFlow(false)

    val saveSuccessful: StateFlow<Boolean> = _saveSuccessful.asStateFlow()

    // The food currently being edited. null means we are creating a new food
    private var editingFood: Food? = null

    // ID of the food that has already been loaded into the form
    private var initializedFoodId: Long? = null

    // Prepares the form for a new food
    fun prepareForNewFood() {
        // Do not reset the form while a save operation is running
        if (_isSaving.value) {
            return
        }

        // Clear the current edit mode
        editingFood = null

        // Clear the initialization tracker
        initializedFoodId = null

        // Clear all form fields
        _name.value = ""
        _description.value = ""
        _category.value = ""
        _price.value = ""
        _preparationTime.value = ""
        _imageUrl.value = ""

        // New food items are available by default
        _isAvailable.value = true

        // Clear previous UI messages
        _errorMessage.value = null
        _saveSuccessful.value = false
    }

    // Loads an existing food into the form for editing
    fun loadFoodForEdit(food: Food) {
        // Do not reload the same food repeatedly
        if (initializedFoodId == food.id) {
            return
        }

        // Remember which food is being edited
        editingFood = food

        // Remember that this food has been initialized
        initializedFoodId = food.id

        // Populate the form with the existing values
        _name.value = food.name
        _description.value = food.description
        _category.value = food.category
        _price.value = food.price.toString()
        _preparationTime.value = food.preparationTimeMinutes?.toString() ?: ""
        _imageUrl.value = food.imageUrl ?: ""
        _isAvailable.value = food.isAvailable

        // Clear old messages
        _errorMessage.value = null
        _saveSuccessful.value = false
    }

    // Updates food name.
    fun onNameChange(value: String) {
        _name.value = value
        clearError()
    }

    // Updates food description.
    fun onDescriptionChange(value: String) {
        _description.value = value
        clearError()
    }

    // Updates food category.
    fun onCategoryChange(value: String) {
        _category.value = value
        clearError()
    }

    // Updates food price.
    fun onPriceChange(value: String) {
        _price.value = value
        clearError()
    }

    // Updates preparation time.
    fun onPreparationTimeChange(value: String) {

        // Only allow digits.
        if (value.all { it.isDigit() }) {
            _preparationTime.value = value
            clearError()
        }
    }

    // Updates image location.
    fun onImageUrlChange(value: String) {
        _imageUrl.value = value
        clearError()
    }

    // Updates food availability.
    fun onAvailabilityChange(value: Boolean) {
        _isAvailable.value = value
        clearError()
    }

    // Saves either a new food or an edited food
    fun saveFood(vendorId: Long) {

        // Prevent duplicate save operations.
        if (_isSaving.value) {
            return
        }
        // Clean the text fields
        val cleanName = _name.value.trim()
        val cleanDescription = _description.value.trim()
        val cleanCategory = _category.value.trim()
        val cleanPrice = _price.value.trim()
        val cleanPreparationTime = _preparationTime.value.trim()

        // Validate food name.
        if (cleanName.isBlank()) {
            _errorMessage.value = "Enter the food name."
            return
        }

        // Validate description.
        if (cleanDescription.isBlank()) {
            _errorMessage.value = "Enter a description for the food."
            return
        }

        // Validate category.
        if (cleanCategory.isBlank()) {
            _errorMessage.value = "Enter a food category."
            return
        }

        // Convert price to Double.
        val parsedPrice = cleanPrice.toDoubleOrNull()

        if (parsedPrice == null || parsedPrice <= 0.0) {
            _errorMessage.value = "Enter a valid price greater than zero."
            return
        }

        // Convert preparation time if supplied.
        val parsedPreparationTime =
            if (cleanPreparationTime.isBlank()) {
                null
            } else {
                cleanPreparationTime.toIntOrNull()
            }

        // Validate preparation time.
        if (
            cleanPreparationTime.isNotBlank() &&
            (parsedPreparationTime == null || parsedPreparationTime <= 0)
        ) {
            _errorMessage.value = "Enter a valid preparation time."
            return
        }

        // Begin saving.
        _isSaving.value = true
        // Clear any previous error
        _errorMessage.value = null

        viewModelScope.launch {

            try {
                // Get the current timestamp
                val now = System.currentTimeMillis()

                // Check whether we are editing an existing food
                val existingFood = editingFood

                if (existingFood == null) {
                    // Create mode - id = 0 tells Room to generate a new primary key
                    val newFood = Food(
                        id = 0L,
                        vendorId = vendorId,
                        name = cleanName,
                        description = cleanDescription,
                        category = cleanCategory,
                        price = parsedPrice,
                        imageUrl = _imageUrl.value.trim().ifBlank { null },
                        isAvailable = _isAvailable.value,
                        preparationTimeMinutes = parsedPreparationTime,
                        createdAt = now,
                        updatedAt = now
                    )

                    // Insert the new food
                    addFoodUseCase(newFood)
                } else {
                    // Edit mode - Keep the existing database ID, vendorID and creation timestamp
                    val updatedFood = existingFood.copy(
                        vendorId = vendorId,
                        name = cleanName,
                        description = cleanDescription,
                        category = cleanCategory,
                        price = parsedPrice,
                        imageUrl = _imageUrl.value.trim().ifBlank { null },
                        isAvailable = _isAvailable.value,
                        preparationTimeMinutes = parsedPreparationTime,
                        updatedAt = now
                    )

                    // Update the existing food
                    updateFoodUseCase(updatedFood)
                }

                // Tell the screen the operation succeeded
                _saveSuccessful.value = true

            } catch (exception: Exception) {

                // Display a user-friendly error.
                _errorMessage.value = exception.message ?: "Unable to save food."
            } finally {
                // Stop the loading state.
                _isSaving.value = false
            }
        }
    }

    // Clears the successful-save event.
    fun clearSaveSuccessful() {
        _saveSuccessful.value = false
    }

    // Clears the current error.
    private fun clearError() {
        _errorMessage.value = null
    }
}