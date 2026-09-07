package com.app.foodvendor.core.ui.components

// Standard Compose modifier
import androidx.compose.ui.Modifier

// Material 3 outlined text field
import androidx.compose.material3.OutlinedTextField

// Material 3 text field colors
import androidx.compose.material3.OutlinedTextFieldDefaults

// Material 3 theme
import androidx.compose.material3.MaterialTheme

// Allows creation of a composable function
import androidx.compose.runtime.Composable

// Represents keyboard configuration
import androidx.compose.foundation.text.KeyboardOptions

// Provides a default keyboard configuration
import androidx.compose.ui.text.input.KeyboardType

// Displays text inside the component
import androidx.compose.material3.Text

// Reusable text field
@Composable
fun VendorTextField(
    // Current value displayed inside the field
    value: String,

    // Called whenever the user changes the text
    onValueChange: (String) -> Unit,

    // Text displayed above/inside the field
    label: String,

    // Modifier supplied by the screen
    modifier: Modifier = Modifier,

    // Optional placeholder text
    placeholder: String? = null,

    // Determines whether the field is enabled
    enabled: Boolean = true,

    // Determines whether the field is read-only
    readOnly: Boolean = false,

    // Determines the keyboard type
    keyboardType: KeyboardType = KeyboardType.Text,

    // Determines whether an error should be displayed
    isError: Boolean = false,

    // Optional error/supporting message
    supportingText: String? = null
) {
    // Material 3 outlined text field
    OutlinedTextField(
        // Current text value
        value = value,

        // Sends changed text back to the caller
        onValueChange = onValueChange,

        // Applies the caller's modifier
        modifier = modifier,

        // Displays the field label
        label = {
            Text(
                text = label
            )
        },

        // Displays a placeholder when the field is empty
        placeholder = {
            // Only display the placeholder when one was supplied
            if (placeholder != null) {
                // Displays placeholder text
                Text(
                    text = placeholder
                )
            }
        },

        // Controls whether the field accepts user input
        enabled = enabled,

        // Controls whether the field is read-only
        readOnly = readOnly,

        // Controls the keyboard shown to the user
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType
        ),

        // Tells Material 3 whether the field is invalid
        isError = isError,

        // Displays supporting/error text underneath the field
        supportingText = {
            // Only show supporting text when provided
            if (supportingText != null) {
                // Display the message
                Text(text = supportingText)
            }
        },

        // Defines our green-focused appearance
        colors = OutlinedTextFieldDefaults.colors(
            // Green border when the field is focused
            focusedBorderColor = MaterialTheme.colorScheme.primary,

            // Normal border color
            unfocusedBorderColor = MaterialTheme.colorScheme.outline,

            // Green label when focused
            focusedLabelColor = MaterialTheme.colorScheme.primary,

            // Normal label color
            unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),

        // Modern rounded corners
        shape = MaterialTheme.shapes.medium,

        // Accessibility-friendly single line
        singleLine = true
    )
}