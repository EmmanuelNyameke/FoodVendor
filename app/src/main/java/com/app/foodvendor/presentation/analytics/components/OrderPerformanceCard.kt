package com.app.foodvendor.presentation.analytics.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.app.foodvendor.domain.model.AnalyticsUiState

@Composable
fun OrderPerformanceCard(uiState: AnalyticsUiState) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "Order Performance",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            PerformanceRow(
                label = "Completed",
                value = uiState.completedOrders
            )

            PerformanceRow(
                label = "Pending",
                value = uiState.pendingOrders
            )

            PerformanceRow(
                label = "Cancelled",
                value = uiState.cancelledOrders
            )

            PerformanceRow(
                label = "Cancellation Rate",
                value = uiState.cancellationRate,
                suffix = "%"
            )
        }
    }
}