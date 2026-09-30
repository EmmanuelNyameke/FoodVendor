package com.app.foodvendor.presentation.analytics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.foodvendor.domain.model.AnalyticsPeriod
import com.app.foodvendor.domain.model.AnalyticsUiState
import com.app.foodvendor.domain.repository.FoodRepository
import com.app.foodvendor.domain.repository.OrderRepository
import com.app.foodvendor.presentation.analytics.utils.buildAnalytics
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AnalyticsViewModel @Inject constructor(
    private val orderRepository: OrderRepository,
    private val foodRepository: FoodRepository
): ViewModel() {
    private val _uiState = MutableStateFlow(AnalyticsUiState())

    val uiState: StateFlow<AnalyticsUiState> = _uiState.asStateFlow()

    private var currentVendorId: Long? = null

    // Starts observing the vendor's orders and menu
    fun startObserving(vendorId: Long) {
        // Prevent duplicate observers
        if (currentVendorId == vendorId) {
            return
        }

        currentVendorId = vendorId

        viewModelScope.launch {
            combine(
                orderRepository.observeOrders(vendorId),
                foodRepository.observeFoods(vendorId)
            ) { orders, foods ->
                buildAnalytics(
                    orders = orders,
                    foods = foods,
                    period = _uiState.value.selectedPeriod
                )
            }.collect { state -> _uiState.value = state }
        }
    }

    // Changes the analytics reporting period
    fun selectPeriod(period: AnalyticsPeriod) {
        _uiState.value = _uiState.value.copy(selectedPeriod = period)
        currentVendorId?.let { vendorId ->
            viewModelScope.launch {
                combine(
                    orderRepository.observeOrders(vendorId),
                    foodRepository.observeFoods(vendorId)
                ){ orders, foods ->
                    buildAnalytics(
                        orders = orders,
                        foods = foods,
                        period = period
                    )
                }.collect { state -> _uiState.value = state }
            }
        }
    }
}