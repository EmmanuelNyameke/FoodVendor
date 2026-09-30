package com.app.foodvendor.presentation.analytics.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.AttachMoney
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.foodvendor.core.utils.formatCurrency
import com.app.foodvendor.domain.model.AnalyticsUiState

@Composable
fun AnalyticsKpiGrid(uiState: AnalyticsUiState) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            KpiCard(
                modifier = Modifier.weight(1f),
                title = "Revenue",
                value = formatCurrency(uiState.totalRevenue),
                icon = Icons.Default.AttachMoney
            )

            KpiCard(
                modifier = Modifier.weight(1f),
                title = "Orders",
                value = uiState.totalOrders.toString(),
                icon = Icons.AutoMirrored.Filled.ReceiptLong
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            KpiCard(
                modifier = Modifier.weight(1f),
                title = "Avg. Order",
                value = formatCurrency(uiState.averageOrderValue),
                icon = Icons.AutoMirrored.Filled.TrendingUp
            )

            KpiCard(
                modifier = Modifier.weight(1f),
                title = "Completion",
                value = "${uiState.completionRate}%",
                icon = Icons.Default.CheckCircle
            )
        }
    }
}