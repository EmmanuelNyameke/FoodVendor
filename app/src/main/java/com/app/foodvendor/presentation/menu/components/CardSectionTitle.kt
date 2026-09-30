package com.app.foodvendor.presentation.menu.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight

/**
 * Small section heading used in the form.
 */
@Composable
fun CardSectionTitle(
    title: String
) {

    Text(
        text = title,
        style =
            MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold
    )
}