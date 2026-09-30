package com.app.foodvendor.presentation.menu

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.app.foodvendor.data.storage.FoodImageStorage
import com.app.foodvendor.domain.model.Food
import com.app.foodvendor.domain.model.SessionState
import com.app.foodvendor.presentation.menu.components.CardSectionTitle
import com.app.foodvendor.presentation.menu.components.FoodImagePreview

// Screen used to create a new food item.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddFoodScreen(
    session: SessionState.LoggedIn,
    onBack: () -> Unit,
    foodToEdit: Food? = null,
    viewModel: AddFoodViewModel = hiltViewModel()
) {
    // Android context used by FoodImageStorage.
    val context = LocalContext.current

    // Collect all form state from the ViewModel.
    val name by viewModel.name.collectAsStateWithLifecycle()

    val description by viewModel.description.collectAsStateWithLifecycle()

    val category by viewModel.category.collectAsStateWithLifecycle()

    val price by viewModel.price.collectAsStateWithLifecycle()

    val preparationTime by viewModel.preparationTime.collectAsStateWithLifecycle()

    val imageUrl by viewModel.imageUrl.collectAsStateWithLifecycle()

    val isAvailable by viewModel.isAvailable.collectAsStateWithLifecycle()

    val isSaving by viewModel.isSaving.collectAsStateWithLifecycle()

    val errorMessage by viewModel.errorMessage.collectAsStateWithLifecycle()

    val saveSuccessful by viewModel.saveSuccessful.collectAsStateWithLifecycle()

    // Initialize the form whenever the selected food changes
    LaunchedEffect(foodToEdit?.id) {
        if (foodToEdit == null) {
            // Prepare a completely empty form
            viewModel.prepareForNewFood()
        } else {
            // Populate the form with the existing food
            viewModel.loadFoodForEdit(foodToEdit)
        }
    }

    // Opens the Android image picker.
    val imagePickerLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { selectedUri: Uri? ->

            if (selectedUri != null) {

                // Copy the selected image into app-private storage.
                val localImageUri =
                    FoodImageStorage.copyImageToInternalStorage(
                        context = context,
                        sourceUri = selectedUri
                    )

                if (localImageUri != null) {

                    viewModel.onImageUrlChange(
                        localImageUri
                    )
                }
            }
        }

    // Return to Menu after successful add/edit.
    LaunchedEffect(saveSuccessful) {

        if (saveSuccessful) {
            // Reset the success event
            viewModel.clearSaveSuccessful()
            // Return to the menu
            onBack()
        }
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Column {

                        Text(
                            text = if (foodToEdit == null) {
                                "Add Food"
                            } else {
                                "Edit Food"
                            },
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = if (foodToEdit == null) {
                                "Create a new menu item"
                            } else {
                                "Update your menu item"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },

                navigationIcon = {

                    IconButton(
                        onClick = onBack,
                        enabled = !isSaving
                    ) {

                        Icon(
                            imageVector =
                                Icons.AutoMirrored.Filled
                                    .ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .verticalScroll(
                    rememberScrollState()
                ),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {

            Spacer(
                modifier = Modifier.height(4.dp)
            )

            Text(
                text = if (foodToEdit == null) {
                    "Food information"
                } else {
                    "Edit food information"
                },
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text =
                    if (foodToEdit == null) {
                        "Add the details customers will see when ordering this item."
                    } else {
                        "Update the details customers will see when ordering this item."
                    },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Food image preview.
            FoodImagePreview(
                imageUrl = imageUrl,
                onRemoveImage = {
                    viewModel.onImageUrlChange("")
                }
            )

            // Image picker.
            OutlinedButton(
                onClick = {
                    imagePickerLauncher.launch("image/*")
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isSaving
            ) {

                Icon(
                    imageVector = Icons.Default.AddPhotoAlternate,
                    contentDescription = null
                )

                Spacer(
                    modifier = Modifier.width(8.dp)
                )

                Text(
                    text =
                        if (imageUrl.isBlank()) {
                            "Select food image"
                        } else {
                            "Change food image"
                        }
                )
            }

            // Basic information section.
            Text(
                text = "Basic information",
                style =
                    MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            // Food name.
            OutlinedTextField(
                value = name,
                onValueChange = viewModel::onNameChange,
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Food name")
                },
                placeholder = {
                    Text("e.g. Jollof Rice")
                },
                singleLine = true,
                enabled = !isSaving
            )

            // Food description.
            OutlinedTextField(
                value = description,
                onValueChange =
                    viewModel::onDescriptionChange,
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Description")
                },
                placeholder = {
                    Text(
                        "Describe the food, ingredients or serving style"
                    )
                },
                minLines = 3,
                maxLines = 5,
                enabled = !isSaving
            )

            // Category.
            OutlinedTextField(
                value = category,
                onValueChange =
                    viewModel::onCategoryChange,
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Category")
                },
                placeholder = {
                    Text("e.g. Main Meals")
                },
                singleLine = true,
                enabled = !isSaving
            )

            // Pricing section.
            Text(
                text = "Pricing",
                style =
                    MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            OutlinedTextField(
                value = price,
                onValueChange = viewModel::onPriceChange,
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Price")
                },
                placeholder = {
                    Text("e.g. 35.00")
                },
                prefix = {
                    Text("GH₵ ")
                },
                singleLine = true,
                enabled = !isSaving,
                keyboardOptions =
                    KeyboardOptions(
                        keyboardType =
                            KeyboardType.Decimal
                    )
            )

            // Preparation section.
            Text(
                text = "Preparation",
                style =
                    MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            OutlinedTextField(
                value = preparationTime,
                onValueChange =
                    viewModel::onPreparationTimeChange,
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Preparation time")
                },
                placeholder = {
                    Text("e.g. 25")
                },
                suffix = {
                    Text("minutes")
                },
                singleLine = true,
                enabled = !isSaving,
                keyboardOptions =
                    KeyboardOptions(
                        keyboardType =
                            KeyboardType.Number
                    )
            )

            // Availability section.
            CardSectionTitle(
                title = "Availability"
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "Available",
                        fontWeight =
                            FontWeight.SemiBold
                    )

                    Text(
                        text =
                            if (isAvailable) {
                                "Customers can order this food."
                            } else {
                                "Customers cannot order this food."
                            },
                        style =
                            MaterialTheme.typography.bodySmall,
                        color =
                            MaterialTheme.colorScheme
                                .onSurfaceVariant
                    )
                }

                Switch(
                    checked = isAvailable,
                    onCheckedChange =
                        viewModel::onAvailabilityChange,
                    enabled = !isSaving
                )
            }

            // Validation/database error.
            if (errorMessage != null) {
                Text(
                    text = errorMessage!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Save button.
            Button(
                onClick = {
                    viewModel.saveFood(
                        vendorId = session.vendorId
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isSaving
            ) {

                if (isSaving) {

                    CircularProgressIndicator(
                        modifier =
                            Modifier
                                .padding(end = 8.dp),
                        strokeWidth = 2.dp
                    )

                    Text(
                        text = if (foodToEdit == null) {
                        "Adding..."
                    } else {
                        "Updating..."
                    })

                } else {

                    Text(
                        text = if (foodToEdit == null) {
                            "Add Food"
                        } else {
                            "Save Changes"
                        }
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(24.dp)
            )
        }
    }
}