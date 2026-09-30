package com.app.foodvendor.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.app.foodvendor.domain.model.SessionState
import com.app.foodvendor.presentation.analytics.AnalyticsScreen
import com.app.foodvendor.presentation.home.HomeScreen
import com.app.foodvendor.presentation.menu.MenuScreen
import com.app.foodvendor.presentation.navigation.VendorBottomNavigation
import com.app.foodvendor.presentation.navigation.VendorDestination
import com.app.foodvendor.presentation.orders.OrdersScreen

@Composable
fun VendorMainScreen(session: SessionState.LoggedIn, onLogout: () -> Unit) {
    var currentDestination by remember {
        mutableStateOf<VendorDestination>(
            VendorDestination.Home
        )
    }

    Scaffold(
        bottomBar = {
            VendorBottomNavigation(
                currentDestination = currentDestination,
                onDestinationSelected = { destination ->
                    currentDestination = destination
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentDestination) {
                VendorDestination.Home -> {
                    HomeScreen(
                        session = session,
                        onNavigate = { destination -> currentDestination = destination }
                    )
                }

                VendorDestination.Orders -> {
                    OrdersScreen(session = session)
                }

                VendorDestination.Menu -> {
                    MenuScreen(session = session)
                }

                VendorDestination.Analytics -> {
                    AnalyticsScreen(session = session)
                }
            }
        }
    }
}