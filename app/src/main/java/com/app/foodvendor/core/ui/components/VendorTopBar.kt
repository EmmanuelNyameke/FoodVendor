package com.app.foodvendor.core.ui.components

// Modifier controls the layout and appearance
import androidx.compose.ui.Modifier

// Material 3 top app bar
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api

// Material 3 top app bar colors
import androidx.compose.material3.TopAppBarDefaults

// Material 3 theme
import androidx.compose.material3.MaterialTheme

// Allows us to create a composable function
import androidx.compose.runtime.Composable

// Displays text
import androidx.compose.material3.Text

// Represents an icon
import androidx.compose.ui.graphics.vector.ImageVector

// Displays an icon
import androidx.compose.material3.Icon

// Displays a clickable icon button
import androidx.compose.material3.IconButton

// Reusable top app bar for vendor screens
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VendorTopBar(
    // Title displayed in the top bar
    title: String,

    // Modifier supplied by the caller
    modifier: Modifier = Modifier,

    // Optional navigation icon
    navigationIcon: ImageVector? = null,

    // Function called when the navigation icon is clicked
    onNavigationClick: (() -> Unit) ? = null,

    // Optional action icon
    actionIcon: ImageVector? = null,

    // Function called when the action icon is clicked
    onActionClick: (() -> Unit) ? = null,

    // Accessibility description for the navigation icon
    navigationContentDescription: String? = null,

    // Accessibility description for the action icon
    actionContentDescription: String? = null
) {
    // Material 3 centered top app bar
    CenterAlignedTopAppBar(
        // Applies the supplied modifier
        modifier = modifier,

        // Displays the screen title
        title = {
            // Displays the title
            Text(
                text = title
            )
        },

        // Optional navigation button
        navigationIcon = {
            // Only show it when both icon and click action exist
            if (navigationIcon != null && onNavigationClick != null) {
                // Creates a clickable icon button
                IconButton(onClick = onNavigationClick) {
                    // Displays the navigation icon
                    Icon(
                        // Uses the provided icon
                        imageVector = navigationIcon,

                        // Provides accessibility information
                        contentDescription = navigationContentDescription
                    )
                }
            }
        },

        // Optional action button
        actions = {
            // Only show it when both icon and click action exist
            if (actionIcon != null && onActionClick != null) {
                // Creates a clickable action button
                IconButton(onClick = onActionClick) {
                    // Displays the action icon
                    Icon(
                        // Uses the provided icon
                        imageVector = actionIcon,
                        // Provides accessibility information
                        contentDescription = actionContentDescription
                    )
                }
            }
        },

        // Configures the top bar colors
        colors = TopAppBarDefaults.topAppBarColors(
            // White to keep the application clean
            containerColor = MaterialTheme.colorScheme.surface,

            // Green is used for the title
            titleContentColor = MaterialTheme.colorScheme.primary
        )
    )
}