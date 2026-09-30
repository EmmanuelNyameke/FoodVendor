package com.app.foodvendor.presentation.orders

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.foodvendor.domain.model.Order
import com.app.foodvendor.domain.model.SessionState
import com.app.foodvendor.presentation.orders.components.EmptyOrdersState
import com.app.foodvendor.presentation.orders.components.OrderCard
import com.app.foodvendor.presentation.orders.components.OrderFilters
import com.app.foodvendor.presentation.orders.components.filterOrders

@Composable
fun OrdersScreen(
    session: SessionState.LoggedIn,
    onOrderClick: (Order) -> Unit = {},
    viewModel: OrdersViewModel = hiltViewModel()
) {
    // Observes all orders from the ViewModel
    val orders by viewModel.orders.collectAsStateWithLifecycle()

    // Observe the selected filter
    val selectedFilter by viewModel.selectedFilter.collectAsStateWithLifecycle()

    // Observe the ID of the order currently being updated
    val updatingOrderId by viewModel.updatingOrderId.collectAsStateWithLifecycle()

    // Start observing this vendor's orders
    LaunchedEffect(session.vendorId) {
        viewModel.startObserving(vendorId = session.vendorId)
    }

    // Apply the selected filter
    val filteredOrders = filterOrders(orders = orders, filter = selectedFilter)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        // Screen title
        Text(
            text = "Orders",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(4.dp))

        // Small description
        Text(
            text = "Manage incoming and active orders.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Status filters
        OrderFilters(selectedFilter = selectedFilter, onFilterSelected = viewModel::selectFilter)

        Spacer(modifier = Modifier.height(16.dp))

        // Display either the empty state or order list
        if (filteredOrders.isEmpty()) {
            EmptyOrdersState(filter = selectedFilter)
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = filteredOrders,
                    key = { order -> order.id }
                ) { order ->
                    OrderCard(
                        order = order,
                        isUpdating = updatingOrderId == order.id,
                        onAdvanceClick = {
                            viewModel.advanceOrder(order)
                        },
                        onCancelClick = {
                            viewModel.cancelOrder(order)
                        },
                        onOrderClick = {
                            onOrderClick(order)
                        }
                    )
                }
            }
        }
    }
}