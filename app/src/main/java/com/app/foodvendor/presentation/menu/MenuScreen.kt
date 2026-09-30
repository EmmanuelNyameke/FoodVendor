package com.app.foodvendor.presentation.menu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.foodvendor.domain.model.Food
import com.app.foodvendor.domain.model.SessionState
import com.app.foodvendor.presentation.menu.components.CategorySection
import com.app.foodvendor.presentation.menu.components.EmptyMenuState
import com.app.foodvendor.presentation.menu.components.MenuFilterRow
import com.app.foodvendor.presentation.menu.components.MenuFoodItemCard
import com.app.foodvendor.presentation.menu.components.MenuLoadingState
import com.app.foodvendor.presentation.menu.components.MenuSearchField
import com.app.foodvendor.presentation.menu.components.MenuSectionHeader
import com.app.foodvendor.presentation.menu.components.MenuStatistics
import com.app.foodvendor.presentation.menu.components.NoMenuResultsState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    session: SessionState.LoggedIn,
    viewModel: MenuViewModel = hiltViewModel()
) {
    // Controls whether Add/Edit food screen is visible
    var showFoodForm by remember { mutableStateOf(false) }

    // Holds the form currently being edited of which null means the form is being used to create a new food
    var foodBeingEdited by remember { mutableStateOf<Food?>(null) }

    // Holds the food waiting for delete confirmation
    var foodBeingDeleted by remember { mutableStateOf<Food?>(null) }

    // Collect the complete Menu UI state
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Start observing the logged-in vendor's menu
    LaunchedEffect(session.vendorId) {
        viewModel.startObserving(vendorId = session.vendorId)
    }

    // Show the Add/Edit Food form instead of the menu list when requested
    if (showFoodForm) {
        AddFoodScreen(
            session = session,
            // Pass the selected food when editing
            foodToEdit = foodBeingEdited,
            onBack = {
                // Close the form
                showFoodForm = false
                // Clear the edit mode
                foodBeingEdited = null
            }
        )
        return
    }

    // Delete confirmation dialog
    foodBeingDeleted?.let { food ->
        AlertDialog(
            onDismissRequest = {
                foodBeingDeleted = null
            },
            title = {
                Text(
                    text = "Delete food?"
                )
            },
            text = {
                Text(
                    text = "Are you sure you want to delete \"${food.name}\"? This action cannot be undone."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        // Delete the food from Room
                        viewModel.deleteFood(
                            foodId = food.id,
                            vendorId = session.vendorId
                        )

                        // Close the dialog
                        foodBeingDeleted = null
                    }
                ) {
                    Text(
                        text = "Delete",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        foodBeingDeleted = null
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }

    // Main menu scaffold
    Scaffold(
        // Top application bar
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "My Menu",
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "${uiState.totalItems} menu items",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )
        },
        // Floating action button for adding food
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    // Make sure we are in Add mode
                    foodBeingEdited = null
                    // Open the form
                    showFoodForm = true
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add food"
                )
            }
        }
    ) { innerPadding ->
        // Main scrollable menu content
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = 16.dp,
                top = 12.dp,
                end = 16.dp,
                bottom = 100.dp
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Introductory menu description
            item {
                Text(
                    text = "Manage your restaurant offerings, prices and availability.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Search field
            item {
                MenuSearchField(
                    query = uiState.searchQuery,
                    onQueryChange = viewModel::onSearchQueryChange
                )
            }

            // Menu statistics
            item {
                MenuStatistics(
                    totalItems = uiState.totalItems,
                    availableItems = uiState.availableItems,
                    unavailableItems = uiState.unavailableItems
                )
            }

            // Availability filters
            item {
                MenuFilterRow(
                    selectedFilter = uiState.selectedFilter,
                    onFilterSelected = viewModel::selectFilter
                )
            }

            // Category section
            if (uiState.categories.isNotEmpty()) {
                item {
                    CategorySection(
                        categories = uiState.categories,
                        selectedCategory = uiState.selectedCategory,
                        onCategorySelected = viewModel::selectCategory
                    )
                }
            }

            // Section heading
            item {
                MenuSectionHeader(
                    resultCount = uiState.filteredFoods.size
                )
            }

            // Display loading indicator
            if (uiState.isLoading) {
                item {
                    MenuLoadingState()
                }
            } else if (uiState.foods.isEmpty()) {
                // Display empty menu when no foods exist.
                item {
                    EmptyMenuState(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 24.dp),
                        onAddFood = {
                            foodBeingEdited = null
                            showFoodForm = true
                        }
                    )
                }
            } else if (uiState.filteredFoods.isEmpty()) {
                item {
                    // Display search/filter empty state
                    NoMenuResultsState()
                }
            } else {
                // Display food cards
                items(
                    items = uiState.filteredFoods,
                    key = { food -> food.id }
                ) { food ->
                    MenuFoodItemCard(
                        food = food,
                        // Availability switch
                        onAvailabilityChange = { available ->
                            viewModel.updateAvailability(
                                foodId = food.id,
                                vendorId = session.vendorId,
                                isAvailable = available
                            )
                        },
                        // Edit button
                        onEdit = {
                            // Store the selected food
                            foodBeingEdited = food

                            // Open the shared form
                            showFoodForm = true
                        },

                        // Delete button
                        onDelete = {
                            // Ask for confirmation first
                            foodBeingDeleted = food
                        }
                    )
                }
            }
        }
    }
}