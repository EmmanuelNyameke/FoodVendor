// Defines the application's main package
package com.app.foodvendor

// Imports Android Bundle
import android.os.Bundle

// Imports ComponentActivity
import androidx.activity.ComponentActivity

// Imports setContent
import androidx.activity.compose.setContent

// Imports Compose state collection
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState

// Imports Hilt Activity annotation
import dagger.hilt.android.AndroidEntryPoint

// Imports the current Hilt Compose ViewModel function.
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

// Imports authentication states
import com.app.foodvendor.domain.model.SessionState

// Imports authentication screens
import com.app.foodvendor.presentation.auth.AuthScreen
import com.app.foodvendor.presentation.auth.SplashScreen

// Imports dashboard
import com.app.foodvendor.presentation.dashboard.DashboardScreen

// Imports application theme
import com.app.foodvendor.core.ui.theme.FoodVendorTheme

// Tells Hilt to inject dependencies into this Activity
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    // Called when Android creates the Activity
    override fun onCreate(savedInstanceState: Bundle?) {

        // Calls the parent implementation
        super.onCreate(savedInstanceState)

        // Creates the Compose UI
        setContent {

            // Applies the Food Vendor application theme
            FoodVendorTheme {

                // Obtains the authentication ViewModel
                val viewModel: com.app.foodvendor.presentation.auth.AuthViewModel =
                    hiltViewModel()

                // Observes authentication state
                val sessionState by viewModel.sessionState.collectAsState()

                // Chooses the screen based on authentication state
                when (val state = sessionState) {

                    // Displays splash while checking DataStore
                    SessionState.Loading -> {
                        SplashScreen()
                    }

                    // Displays Login/Sign Up when logged out
                    SessionState.LoggedOut -> {
                        AuthScreen()
                    }

                    // Displays Dashboard when logged in
                    is SessionState.LoggedIn -> {
                        DashboardScreen(
                            session = state,
                            onLogout = viewModel::logout
                        )
                    }
                }
            }
        }
    }
}