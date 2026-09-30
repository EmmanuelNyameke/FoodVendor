package com.app.foodvendor.presentation.orders

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.foodvendor.domain.model.Order
import com.app.foodvendor.domain.model.OrderFilter
import com.app.foodvendor.domain.model.OrderStatus
import com.app.foodvendor.domain.usecase.ObserveOrdersUseCase
import com.app.foodvendor.domain.usecase.UpdateOrderStatusUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OrdersViewModel @Inject constructor(private val observeOrdersUseCase: ObserveOrdersUseCase, private val updateOrderStatusUseCase: UpdateOrderStatusUseCase): ViewModel() {
    // All orders currently loaded for the vendor
    private val _orders = MutableStateFlow<List<Order>>(emptyList())

    // Public read-only version of the orders state
    val orders: StateFlow<List<Order>> = _orders.asStateFlow()

    // Currently selected filter
    private val _selectedFilter = MutableStateFlow(OrderFilter.ALL)

    // Public read-only filter state
    val selectedFilter: StateFlow<OrderFilter> = _selectedFilter.asStateFlow()

    // Prevents duplicate observation when the same vendor is supplied to the ViewModel again
    private var currentVendorId: Long? = null

    // Tracks the order currently being updated
    private val _updatingOrderId = MutableStateFlow<Long?>(null)

    // Public read-only updating order ID
    val updatingOrderId: StateFlow<Long?> = _updatingOrderId.asStateFlow()

    // Starts observing orders for the logged-in vendor
    fun startObserving(vendorId: Long) {
        // Do not start another collector for the same vendor
        if (currentVendorId == vendorId) {
            return
        }

        // Remember which vendor is currently being observed
        currentVendorId = vendorId

        // Start collecting orders from Room
        viewModelScope.launch {
            observeOrdersUseCase(vendorId).collect { orderList ->
                // Update the UI state whenever Room changes
                _orders.value = orderList
            }
        }
    }

    // Changes the currently selected filter
    fun selectFilter(filter: OrderFilter) {
        _selectedFilter.value = filter
    }

    // Moves an order to the next valid status
    fun advanceOrder(order: Order) {
        // Determine the next status
        val nextStatus = when (order.status) {
            OrderStatus.PENDING -> OrderStatus.ACCEPTED
            OrderStatus.ACCEPTED -> OrderStatus.PREPARING
            OrderStatus.PREPARING -> OrderStatus.READY
            OrderStatus.READY -> OrderStatus.COMPLETED

            // Completed and canceled orders cannot be advanced any further
            OrderStatus.COMPLETED, OrderStatus.CANCELLED -> return
        }

        updateStatus(orderId = order.id, vendorId = order.vendorId, status = nextStatus)
    }

    // Cancels an order that is still active
    fun cancelOrder(order: Order) {
        // Completed and already-canceled orders cannot be canceled
        if (order.status == OrderStatus.COMPLETED || order.status == OrderStatus.CANCELLED) {
            return
        }
        updateStatus(orderId = order.id, vendorId = order.vendorId, status = OrderStatus.CANCELLED)
    }

    // Performs the actual database status update
    private fun updateStatus(orderId: Long, vendorId: Long, status: OrderStatus) {
        // Remember which order is currently being updated
        _updatingOrderId.value = orderId

        viewModelScope.launch {
            try {
                // Update the order in Room
                updateOrderStatusUseCase(orderId = orderId, vendorId = vendorId, status = status.name)
            } finally {
                // Remove the loading state whether the operation succeeds or fails
                _updatingOrderId.value = null
            }
        }
    }
}