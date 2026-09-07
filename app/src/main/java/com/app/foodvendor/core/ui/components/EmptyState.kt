package com.app.foodvendor.core.ui.components

// Allows us to arrange UI vertically
import androidx.compose.foundation.layout.Column

// Centers the content horizontally
import androidx.compose.foundation.layout.Arrangement

// Standard Compose modifier
import androidx.compose.ui.Modifier

// Material 3 typography
import androidx.compose.material3.MaterialTheme

// Displays text
import androidx.compose.material3.Text

// Allows creation of a composable function
import androidx.compose.runtime.Composable

// Defines vertical spacing
import androidx.compose.foundation.layout.Spacer

// Defines spacer height
import androidx.compose.foundation.layout.height

// Define dimensions
import androidx.compose.ui.unit.dp

// Centers content horizontally
import androidx.compose.ui.Alignment

// Displays a message when there is no data to show
@Composable
fun EmptyState(
    // Main empty-state heading
    title: String,

    // Additional explanation
    message: String,

    // Modifier supplied by the caller
    modifier: Modifier = Modifier
) {
    // Arrange the title and message vertically
    Column(
        // Applies the supplied modifier
        modifier = modifier,

        // Centers the content vertically
        verticalArrangement = Arrangement.Center,

        // Centers the content horizontally
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Displays the main heading
        Text(
            // Uses the supplied title
            text = title,

            // Uses the application's title typography
            style = MaterialTheme.typography.titleLarge,

            // Uses the green brand color
            color = MaterialTheme.colorScheme.primary
        )

        // Adds space between the title and message
        Spacer(
            modifier = Modifier.height(8.dp)
        )

        // Displays the explanatory message
        Text(
            // Uses the supplied message
            text = message,

            // Uses normal body typography
            style = MaterialTheme.typography.bodyMedium,

            // Uses secondary text color
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}