package com.app.foodvendor.presentation.orders.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.app.foodvendor.domain.model.OrderStatus

@Composable
fun OrderStatusBadge(status: OrderStatus, modifier: Modifier = Modifier) {
    // Choose a background color based on the order status
    val backgroundColor = when (status) {
        OrderStatus.PENDING -> Color(0xFFFFF3CD)
        OrderStatus.ACCEPTED -> Color(0xFFE3F2FD)
        OrderStatus.PREPARING -> Color(0xFFE8EAF6)
        OrderStatus.READY -> Color(0xFFE8F5E9)
        OrderStatus.COMPLETED -> Color(0xFFDFF3E4)
        OrderStatus.CANCELLED -> Color(0xFFFFE5E5)
    }

    // Choose a text color that matches the status
    val textColor = when (status) {
        OrderStatus.PENDING -> Color(0xFF856404)
        OrderStatus.ACCEPTED -> Color(0xFF1565C0)
        OrderStatus.PREPARING -> Color(0xFF3949AB)
        OrderStatus.READY -> Color(0xFF2E7D32)
        OrderStatus.COMPLETED -> Color(0xFF1B5E20)
        OrderStatus.CANCELLED ->Color(0xFFC62828)
    }

    Text(
        text = status.name
            .lowercase()
            .replaceFirstChar { it.uppercase() },
        color = textColor,
        style = MaterialTheme.typography.labelMedium,
        modifier = modifier
            .background(color = backgroundColor, shape = RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 5.dp)
    )
}