package com.app.foodvendor.presentation.auth

// Imports compose layout
import android.window.SplashScreen
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize

// Imports Material components
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

// Imports compose
import androidx.compose.runtime.Composable

// Imports Modifier
import androidx.compose.ui.Modifier

// Displays the initial loading screen
@Composable
fun SplashScreen() {
    // Creates content vertically
    Column(
        modifier = Modifier.fillMaxSize(),

        // Centers the content horizontally
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        // Displays application name
        Text(
            text = "Food Vendor",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        // Displays a loading indicator
        CircularProgressIndicator()
    }
}