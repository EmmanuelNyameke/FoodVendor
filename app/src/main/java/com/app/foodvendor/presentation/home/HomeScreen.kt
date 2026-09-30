package com.app.foodvendor.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.foodvendor.domain.model.SessionState
import com.app.foodvendor.presentation.home.components.EmptyActiveOrders
import com.app.foodvendor.presentation.home.components.HomeHeader
import com.app.foodvendor.presentation.home.components.HomeOrderCard
import com.app.foodvendor.presentation.home.components.PendingOrderAlert
import com.app.foodvendor.presentation.home.components.QuickActionsSection
import com.app.foodvendor.presentation.home.components.RestaurantOverviewCard
import com.app.foodvendor.presentation.home.components.RestaurantStatusCard
import com.app.foodvendor.presentation.home.components.SectionHeader
import com.app.foodvendor.presentation.home.components.TodayPerformanceCard
import com.app.foodvendor.presentation.navigation.VendorDestination

@Composable
fun HomeScreen(
    session: SessionState.LoggedIn,

    // Allows Home to navigate to another bottom-navigation destination
    onNavigate: (VendorDestination) -> Unit = {},

    // Hilt provides the HomeViewModel
    viewModel: HomeViewModel = hiltViewModel()
) {
    // Collect Home data from the ViewModel
    val homeUiState by viewModel.homeUiState.collectAsStateWithLifecycle()

    // Start observing this vendor's orders
    LaunchedEffect(session.vendorId) {
        viewModel.startObserving(
            vendorId = session.vendorId
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Restaurant Header
        item {
            Spacer(modifier = Modifier.height(16.dp))

            HomeHeader(
                businessName = session.businessName,
//                onMenuClick = {
//                    onNavigate(
//                        VendorDestination.Menu
//                    )
//                }
            )
        }

        // Restaurant status - open/close
        item {
            RestaurantStatusCard(
                isOpen = homeUiState.isRestaurantOpen,
                onStatusChange = viewModel::setRestaurantOpen
            )
        }

        // Today's performance
        item {
            TodayPerformanceCard(
                revenue = homeUiState.todayRevenue,
                orders = homeUiState.todayOrders,
                pending = homeUiState.pendingOrders,
                completed = homeUiState.completedOrders
            )
        }

        // Pending order alert
        if (homeUiState.pendingOrders > 0) {
            item {
                PendingOrderAlert(
                    pendingOrders = homeUiState.pendingOrders,
                    onClick = {
                        onNavigate(
                            VendorDestination.Orders
                        )
                    }
                )
            }
        }

        // Quick Actions
        item {
            QuickActionsSection(
                onOrdersClick = {
                    onNavigate(
                        VendorDestination.Orders
                    )
                },
                onMenuClick = {
                    onNavigate(
                        VendorDestination.Menu
                    )
                },
                onAnalyticsClick = {
                    onNavigate(
                        VendorDestination.Analytics
                    )
                }
            )
        }

        // Active orders
        item {
            SectionHeader(
                title = "Active orders",
                actionText = "View all",
                onActionClick = {
                    onNavigate(
                        VendorDestination.Orders
                    )
                }
            )
        }

        if (homeUiState.activeOrders.isEmpty()) {
            item {
                EmptyActiveOrders()
            }
        } else {
            items(
                items = homeUiState.activeOrders,
                key = { order -> order.id }
            ) { order ->
                HomeOrderCard(order = order)
            }
        }

        // Restaurant overview
        item {
            SectionHeader(
                title = "Restaurant overview",
                actionText = "Analytics",
                onActionClick = {
                    onNavigate(
                        VendorDestination.Analytics
                    )
                }
            )
        }

        item {
            RestaurantOverviewCard(
                todayOrders = homeUiState.todayOrders,
                pendingOrders = homeUiState.pendingOrders,
                completedOrders = homeUiState.completedOrders,
                revenue = homeUiState.todayRevenue
            )
        }

        // End spacing
        item {
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}