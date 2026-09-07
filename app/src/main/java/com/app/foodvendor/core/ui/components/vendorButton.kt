package com.app.foodvendor.core.ui.components

// Imports the standard compose modifier used to control the size, padding, alignment, and appearance of a component
import androidx.compose.ui.Modifier

// Imports the Material 3 button component
import androidx.compose.material3.Button

// Imports Material 3 button shape configuration
import androidx.compose.material3.ButtonDefaults

// Imports Material 3 typography and color theme
import androidx.compose.material3.MaterialTheme

// Allows us to create our own composable function
import androidx.compose.runtime.Composable

// Allows us to arrange content horizontally
import androidx.compose.foundation.layout.Row

// Allows us to add spacing between items
import androidx.compose.foundation.layout.Spacer

// Allows us to define the width of the spacing
import androidx.compose.foundation.layout.width

// Allows us to define dimensions such as 8.dp and 16.dp
import androidx.compose.ui.unit.dp

// Allows us to display text
import androidx.compose.material3.Text

// Allows callers to pass an icon into the button
import androidx.compose.ui.graphics.vector.ImageVector

// Allows us to display an icon
import androidx.compose.material3.Icon

// Reusable primary button
@Composable
fun VendorButton(
    // Text displayed inside the button
    text: String,

    // Function that is called when the user tabs the button
    onClick: () -> Unit,

    // Modifier allows the screen using this component to control its size and position
    modifier: Modifier = Modifier,

    // Determines whether the button can currently be clicked
    enabled: Boolean = true,

    // Optional icon displayed before the button text
    icon: ImageVector? = null
) {
    // Material 3 filled button is used as our primary action component
    Button(
        // Executes the function supplied by the caller
        onClick = onClick,

        // Applies the modifier supplied by the caller
        modifier = modifier,

        // Prevents interaction when enabled is false
        enabled = enabled,

        // Defines the colors used by the button
        colors = ButtonDefaults.buttonColors(
            // Our green brand color is the primary button color
            containerColor = MaterialTheme.colorScheme.primary,

            // White provides string contrast against green
            contentColor = MaterialTheme.colorScheme.onPrimary,

            // Slightly faded green for disabled buttons
            disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.40f),

            // Keeps disabled text readable
            disabledContentColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.70f)
        ),
        // Gives the button modern rounded corners
        shape = MaterialTheme.shapes.medium
    ) {
        // Row places the icon and text next to each other
        Row {
            // Only display the icon when one was provided
            if (icon != null) {
                // Display the supplied icon
                Icon(
                    // Uses the ImageVector passed to the component
                    imageVector = icon,

                    // Provides an accessibility description
                    contentDescription = null
                )

                // Adds space between the icon and text
                Spacer(
                    modifier = Modifier.width(8.dp)
                )
            }

            // Displays the button text
            Text(
                text = text
            )
        }
    }
}