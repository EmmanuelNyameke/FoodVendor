package com.app.foodvendor.presentation.dashboard

// Imports Compose layout
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding

// Imports Material Components
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton

// Imports compose
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

// Imports Modifier
import androidx.compose.ui.unit.dp

// Imports greeting utils
import com.app.foodvendor.core.utils.getGreeting

// Imports session state
import com.app.foodvendor.domain.model.SessionState

// Displays the vendor dashboard
@Composable
fun DashboardScreen(
    // Receives the authenticated vendor information
    session: SessionState.LoggedIn,

    // Receives logout callback
    onLogout: () -> Unit
) {
    // Controls whether the logout confirmation dialog is visible
    var showLogoutDialog by remember {
        mutableStateOf(false)
    }

    // Creates dashboard layout
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),

        // Place content in center
        verticalArrangement = Arrangement.Center
    ) {
        // Displays the Greeting message
        Text(
            text = "${getGreeting()}, ${session.businessName}",
            style = MaterialTheme.typography.headlineMedium
        )

        // Displays the vendor email
        Text(
            text = session.email,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(top = 8.dp)
        )

        // Displays dashboard description
        Text(
            text = "Vendor Dashboard",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(top = 24.dp)
        )

        // Displays the logout button
        Button(onClick = {
            // Opens the confirmation dialog
            showLogoutDialog = true
        },
            modifier = Modifier.padding(top = 24.dp)) {
            // Displays button text
            Text("Logout")
        }
    }

    // Shows the confirmation dialog when requested
    if (showLogoutDialog) {
        // Creates the logout confirmation dialog
        AlertDialog(
            onDismissRequest = {
                // Closes the dialog
                showLogoutDialog = false
            },

            // Dialog title
            title = {
                Text("Logout")
            },

            // Dialog message
            text = {
                Text("Are you sure you want to logout?")
            },

            // Cancel button
            dismissButton = {
                // Creates the cancel button
                TextButton(
                    onClick = {
                        // Close the dialog
                        showLogoutDialog = false
                    }
                ) {
                    // Displays cancel text
                    Text("Cancel")
                }
            },

            // Confirmation button
            confirmButton = {
                // Creates the confirmation button
                TextButton(
                    onClick = {
                        // Closes the dialog
                        showLogoutDialog = false

                        // Performs logout
                        onLogout()
                    }
                ) {
                    // Displays confirmation text
                    Text("Logout")
                }
            }
        )
    }
}