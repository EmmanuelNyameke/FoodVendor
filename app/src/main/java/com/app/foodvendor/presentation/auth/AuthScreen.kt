package com.app.foodvendor.presentation.auth

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun AuthScreen() {

    // Control which authentication form is displayed
    var showSignUp by remember {
        mutableStateOf(false)
    }

    // Show signup when requested
    if (showSignUp) {

        SignUpScreen(
            onLoginClick = {
                showSignUp = false
            }
        )

    } else {

        LoginScreen(
            onSignUpClick = {
                showSignUp = true
            }
        )
    }
}