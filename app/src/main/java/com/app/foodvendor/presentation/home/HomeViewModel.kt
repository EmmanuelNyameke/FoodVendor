package com.app.foodvendor.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.foodvendor.domain.model.HomeOrderItem
import com.app.foodvendor.domain.model.HomeUiState
import com.app.foodvendor.domain.model.OrderStatus
import com.app.foodvendor.domain.repository.FoodRepository
import com.app.foodvendor.domain.repository.OrderRepository
import com.app.foodvendor.domain.repository.VendorRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(

    // Repository used to observe this vendor's orders.
    private val orderRepository: OrderRepository,
    private val foodRepository: FoodRepository,
    private val vendorRepository: VendorRepository

) : ViewModel() {

    // Holds all information displayed on the Home screen.
    private val _homeUiState = MutableStateFlow(
        HomeUiState()
    )

    // Exposes Home state as read-only state.
    val homeUiState: StateFlow<HomeUiState> =
        _homeUiState.asStateFlow()

    // Stores the vendor currently being observed.
    private var currentVendorId: Long? = null

    //Starts observing the current vendor's orders.
    fun startObserving(vendorId: Long) {

        // Prevent creating duplicate observers.
        if (currentVendorId == vendorId) {
            return
        }

        // Remember the current vendor.
        currentVendorId = vendorId

        // Start observing orders.
        viewModelScope.launch {
            combine(
                orderRepository.observeOrders(vendorId),
                foodRepository.observeFoods(vendorId),
                vendorRepository.observeVendor(vendorId)
            ) { orders, foods, vendor ->
                val startOfDay = getStartOfDay()
                val todayOrders = orders.filter { it.createdAt >= startOfDay }
                val pendingOrders = todayOrders.count { it.status == OrderStatus.PENDING }
                val completedOrders = todayOrders.count { it.status == OrderStatus.COMPLETED }
                val todayRevenue = todayOrders.filter { it.status == OrderStatus.COMPLETED }
                    .sumOf { it.amount }
                val availableMenuItems = foods.count { it.isAvailable }
                val unavailableMenuItems = foods.count { !it.isAvailable }
                val activeOrders = orders
                    .filter { it.status != OrderStatus.COMPLETED && it.status != OrderStatus.CANCELLED }
                    .sortedByDescending { it.createdAt }
                    .take(5)
                    .map { order ->
                        HomeOrderItem(
                            id = order.id,
                            customerName = order.customerName,
                            amount = order.amount,
                            status = order.status,
                            createdAt = order.createdAt
                        )
                    }
                HomeUiState(
                    // Read the value directly from Room
                    isRestaurantOpen = vendor?.isOpen ?: true,
                    todayOrders = todayOrders.size,
                    pendingOrders = pendingOrders,
                    completedOrders = completedOrders,
                    todayRevenue = todayRevenue,
                    totalMenuItems = foods.size,
                    availableMenuItems = availableMenuItems,
                    unavailableMenuItems = unavailableMenuItems,
                    activeOrders = activeOrders,
                    isLoading = false
                )
            }.collect { state -> _homeUiState.value = state }
        }
    }

    // Changes the restaurant's open/closed state
    fun setRestaurantOpen(isOpen: Boolean) {
        val vendorId = currentVendorId ?: return
        viewModelScope.launch {
            vendorRepository.updateOpenStatus(
                vendorId = vendorId,
                isOpen = isOpen
            )
        }
    }

    // Gets midnight at the beginning of today.
    private fun getStartOfDay(): Long {

        // Get the current local date.
        val calendar = Calendar.getInstance()

        // Set the time to midnight.
        calendar.set(Calendar.HOUR_OF_DAY, 0)

        // Reset minutes.
        calendar.set(Calendar.MINUTE, 0)

        // Reset seconds.
        calendar.set(Calendar.SECOND, 0)

        // Reset milliseconds.
        calendar.set(Calendar.MILLISECOND, 0)

        // Return the timestamp.
        return calendar.timeInMillis
    }
}