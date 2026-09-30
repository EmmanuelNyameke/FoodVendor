package com.app.foodvendor.presentation.orders.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.app.foodvendor.domain.model.OrderFilter

@Composable
fun OrderFilters(
    selectedFilter: OrderFilter,
    onFilterSelected: (OrderFilter) -> Unit
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(
            count = OrderFilter.entries.size
        ) { index ->
            val filter = OrderFilter.entries[index]

            FilterChip(
                selected = selectedFilter == filter,
                onClick = {
                    onFilterSelected(filter)
                },
                label = {
                    Text(text = filterLabel(filter))
                }
            )
        }
    }
}