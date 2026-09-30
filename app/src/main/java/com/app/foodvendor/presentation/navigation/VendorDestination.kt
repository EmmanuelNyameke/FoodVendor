package com.app.foodvendor.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.ui.graphics.vector.ImageVector

sealed class VendorDestination(val label: String, val icon: ImageVector) {
    data object Home : VendorDestination(
        label = "Home",
        icon = Icons.Default.Home
    )

    data object Orders : VendorDestination(
        label = "Orders",
        icon = Icons.AutoMirrored.Filled.ReceiptLong
    )

    data object Menu : VendorDestination(
        label = "Menu",
        icon = Icons.AutoMirrored.Filled.MenuBook
    )

    data object Analytics : VendorDestination(
        label = "Analytics",
        icon = Icons.Default.Analytics
    )
}