package com.app.foodvendor.presentation.menu.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MenuStatistics(totalItems: Int, availableItems: Int, unavailableItems: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        MenuStatisticsCard(
            modifier = Modifier.weight(1f),
            value = totalItems.toString(),
            label = "Items"
        )

        MenuStatisticsCard(
            modifier = Modifier.weight(1f),
            value = availableItems.toString(),
            label = "Available"
        )

        MenuStatisticsCard(
            modifier = Modifier.weight(1f),
            value = unavailableItems.toString(),
            label = "Unavailable"
        )
    }
}