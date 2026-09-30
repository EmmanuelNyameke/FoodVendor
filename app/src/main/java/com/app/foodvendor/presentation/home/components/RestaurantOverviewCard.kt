package com.app.foodvendor.presentation.home.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.PendingActions
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.foodvendor.core.utils.formatCurrency

@Composable
fun RestaurantOverviewCard(
    todayOrders: Int,
    pendingOrders: Int,
    completedOrders: Int,
    revenue: Double
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            OverviewRow(
                icon = Icons.AutoMirrored.Filled.ReceiptLong,
                label = "Today's Orders",
                value = todayOrders.toString()
            )

            Spacer(modifier = Modifier.height(14.dp))

            OverviewRow(
                icon = Icons.Default.PendingActions,
                label = "Pending Orders",
                value = pendingOrders.toString()
            )

            Spacer(modifier = Modifier.height(14.dp))

            OverviewRow(
                icon = Icons.Default.CheckCircle,
                label = "Completed Orders",
                value = completedOrders.toString()
            )

            Spacer(modifier = Modifier.height(14.dp))

            OverviewRow(
                icon = Icons.Default.Fastfood,
                label = "Today's Revenue",
                value = formatCurrency(revenue)
            )
        }
    }
}