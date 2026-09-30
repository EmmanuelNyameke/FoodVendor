package com.app.foodvendor.presentation.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun VendorBottomNavigation(
    currentDestination: VendorDestination,
    onDestinationSelected: (VendorDestination) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        HorizontalDivider()

        NavigationBar {
            val destinations = listOf(
                VendorDestination.Home,
                VendorDestination.Orders,
                VendorDestination.Menu,
                VendorDestination.Analytics
            )

            destinations.forEach { destination ->
                NavigationBarItem(
                    selected = currentDestination == destination,
                    onClick = {
                        onDestinationSelected(destination)
                    },

                    icon = {
                        Icon(
                            imageVector = destination.icon,
                            contentDescription = destination.label
                        )
                    },

                    label = {
                        Text(
                            text = destination.label
                        )
                    }
                )
            }
        }
    }
}