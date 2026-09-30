package com.app.foodvendor.presentation.analytics.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.app.foodvendor.domain.model.AnalyticsPoint

@Composable
fun SimpleAnalyticsChart(points: List<AnalyticsPoint>) {
    val primaryColor = MaterialTheme.colorScheme.primary
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
    ) {
        if (points.size < 2) {
            return@Canvas
        }

        val maximum = points.maxOf { it.value }.coerceAtLeast(1.0)
        val horizontalStep = size.width / (points.size - 1)
        val path = Path()
        points.forEachIndexed { index, point ->
            val x = index * horizontalStep
            val normalized = point.value / maximum
            val y = size.height - (normalized * size.height)
            if (index == 0) {
                path.moveTo(x, y.toFloat())
            } else {
                path.lineTo(x, y.toFloat())
            }
        }

        drawPath(
            path = path,
            color = primaryColor,
            style = Stroke(width = 5f)
        )

        points.forEachIndexed { index, point ->
            val x = index * horizontalStep
            val normalized = point.value / maximum
            val y = size.height - (normalized * size.height)

            drawCircle(
                color = primaryColor,
                radius = 5f,
                center = Offset(x, y.toFloat())
            )
        }
    }
}