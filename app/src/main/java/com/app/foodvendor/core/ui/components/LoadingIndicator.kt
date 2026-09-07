package com.app.foodvendor.core.ui.components

// Allows us to arrange the loading indicator
import androidx.compose.foundation.layout.Box

// Makes the Box fill the available screen space
import androidx.compose.foundation.layout.fillMaxSize

// Centers content inside the Box
//import androidx.compose.contentAlignment

// Standard compose modifier
import androidx.compose.ui.Modifier

// Material 3 circular progress indicator
import androidx.compose.material3.CircularProgressIndicator

// Allows creation of a composable function
import androidx.compose.runtime.Composable

// Material 3 theme
import androidx.compose.material3.MaterialTheme

/**
 * Full-screen loading indicator.
 *
 * We will use this when the application is waiting for
 * data from Room, the network, or another background task.
 */
@Composable
fun LoadingIndicator(modifier: Modifier = Modifier) {
    // Box allows us to place the loading indicator exactly in the center of the available space
    Box(
        // Makes the Box occupy all available space
        modifier = modifier.fillMaxSize(),

        // Places its content in the center
        contentAlignment = androidx.compose.ui.Alignment.Center
    ) {
        // Displays the Material 3 loading animation
        CircularProgressIndicator(
            // Uses our green brand color
            color = MaterialTheme.colorScheme.primary
        )
    }
}