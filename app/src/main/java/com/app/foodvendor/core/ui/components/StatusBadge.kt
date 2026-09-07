package com.app.foodvendor.core.ui.components

// Creates a rounded background.
import androidx.compose.foundation.background

// Allows us to arrange content.
import androidx.compose.foundation.layout.Row

// Adds horizontal spacing.
import androidx.compose.foundation.layout.padding

// Defines the shape of the badge.
import androidx.compose.foundation.shape.RoundedCornerShape

// Displays text.
import androidx.compose.material3.Text

// Allows creation of a composable function.
import androidx.compose.runtime.Composable

// Provides dimensions.
import androidx.compose.ui.unit.dp

// Provides typography and colors.
import androidx.compose.material3.MaterialTheme

// Allows us to specify text alignment.
import androidx.compose.ui.text.style.TextAlign

// Allows us to convert the status into a display color.
import androidx.compose.ui.graphics.Color


// Displays the current state of an order
@Composable
fun StatusBadge(

    // Current order status.
    status: String
) {

    // Convert the status to uppercase so that
    // "preparing" and "PREPARING" behave consistently.
    val normalizedStatus = status.uppercase()

    // Select a background color based on the order status.
    val backgroundColor = when (normalizedStatus) {

        // New orders use a light green background.
        "NEW" -> MaterialTheme.colorScheme.primaryContainer

        // Preparing orders use the same brand family.
        "PREPARING" -> MaterialTheme.colorScheme.primaryContainer

        // Ready orders use the primary green.
        "READY" -> MaterialTheme.colorScheme.primary

        // Completed orders use a subtle green.
        "COMPLETED" -> BrandStatusCompleted

        // Cancelled orders use a neutral gray.
        "CANCELLED" -> BrandStatusCancelled

        // Unknown statuses use a neutral background.
        else -> MaterialTheme.colorScheme.surfaceVariant
    }

    // Select the text color based on the status.
    val textColor = when (normalizedStatus) {

        // Dark green text on light green.
        "NEW",
        "PREPARING" ->
            MaterialTheme.colorScheme.onPrimaryContainer

        // White text on primary green.
        "READY" ->
            MaterialTheme.colorScheme.onPrimary

        // Dark green text for completed orders.
        "COMPLETED" ->
            BrandStatusCompletedText

        // Dark text for cancelled orders.
        "CANCELLED" ->
            BrandStatusCancelledText

        // Normal secondary text for unknown statuses.
        else ->
            MaterialTheme.colorScheme.onSurfaceVariant
    }

    // Row is used because the badge contains text horizontally.
    Row(

        // Adds padding around the text.
        modifier = androidx.compose.ui.Modifier
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(50)
            )
            .padding(
                horizontal = 12.dp,
                vertical = 6.dp
            )
    ) {

        // Displays the status text.
        Text(

            // Display the normalized status.
            text = normalizedStatus,

            // Uses small label typography.
            style = MaterialTheme.typography.labelMedium,

            // Applies the selected text color.
            color = textColor,

            // Centers the text.
            textAlign = TextAlign.Center
        )
    }
}

// Additional status colors.
// These are functional colors used by the badge.

// Completed order background.
private val BrandStatusCompleted =
    Color(0xFFE8F5EE)

// Completed order text.
private val BrandStatusCompletedText =
    Color(0xFF006B32)

// Cancelled order background.
private val BrandStatusCancelled =
    Color(0xFFF1F3F2)

// Cancelled order text.
private val BrandStatusCancelledText =
    Color(0xFF4A4A4A)