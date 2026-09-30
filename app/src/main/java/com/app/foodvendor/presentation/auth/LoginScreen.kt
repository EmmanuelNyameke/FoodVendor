// Defines the package where this login screen belongs.
package com.app.foodvendor.presentation.auth


// Imports Arrangement for positioning elements vertically.
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box

// Imports Column for arranging UI elements vertically.
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer

// Imports fillMaxSize so the screen can occupy the entire screen.
import androidx.compose.foundation.layout.fillMaxSize

// Imports fillMaxWidth so components can use the available width.
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding

// Imports padding for adding space around UI components.
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions

// Imports the collection of Material icons.
import androidx.compose.material.icons.Icons

// Imports the normal eye icon used to indicate that a password is visible.
import androidx.compose.material.icons.filled.Visibility

// Imports the crossed-out eye icon used to indicate that a password is hidden.
import androidx.compose.material.icons.filled.VisibilityOff

// Imports the Material 3 Button component.
import androidx.compose.material3.Button

// Imports the Material 3 Icon component.
import androidx.compose.material3.Icon

// Imports IconButton for creating a clickable icon.
import androidx.compose.material3.IconButton

// Imports MaterialTheme for accessing the application's theme.
import androidx.compose.material3.MaterialTheme

// Imports OutlinedTextField for the email and password fields.
import androidx.compose.material3.OutlinedTextField

// Imports Text for displaying text.
import androidx.compose.material3.Text

// Hides password characters such as "123456".
import androidx.compose.ui.text.input.PasswordVisualTransformation

// Shows the password normally when visibility is enabled.
import androidx.compose.ui.text.input.VisualTransformation


// Allows this function to be used as a Compose UI function.
import androidx.compose.runtime.Composable

// Allows us to use the Kotlin "by" syntax with Compose state.
import androidx.compose.runtime.getValue

// Allows us to observe StateFlow values from the ViewModel.
import androidx.compose.runtime.collectAsState

// Imports Modifier for controlling layout and appearance.
import androidx.compose.ui.Modifier

// Imports dp, which is used for screen spacing.
import androidx.compose.ui.unit.dp

// Imports KeyboardOptions for configuring the keyboard.
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction

// Imports KeyboardType for selecting the appropriate keyboard.
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp

// Imports the current Hilt Compose ViewModel function.
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.app.foodvendor.core.ui.theme.FoodDarkGreen
import com.app.foodvendor.core.ui.theme.FoodGreen
import com.app.foodvendor.core.ui.theme.FoodLightGreen

// Marks this function as a Jetpack Compose UI function.
@Composable
// Creates the login screen used by the vendor application.
fun LoginScreen(

    // Gets AuthViewModel from Hilt.
    // Hilt automatically creates the ViewModel and provides its dependencies.
    viewModel: AuthViewModel = hiltViewModel(),
    onSignUpClick: () -> Unit
) {

    // Collects the current email value from the ViewModel.
    val email by viewModel.email.collectAsState()


    // Collects the current password value from the ViewModel.
    val password by viewModel.password.collectAsState()


    // Collects whether the password should currently be visible.
    val passwordVisible by viewModel.passwordVisible.collectAsState()


    // Collects whether the login operation is currently running.
    val isLoggingIn by viewModel.isLoggingIn.collectAsState()


    // Collects the current login error.
    val loginError by viewModel.loginError.collectAsState()

    // Focus / Scroll helpers
    val focusManager = LocalFocusManager.current
    val passwordFocus = remember { FocusRequester() }
    val scrollState = rememberScrollState()

    // Root gradient background
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(FoodLightGreen, MaterialTheme.colorScheme.background)
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding()
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Branded logo badge
            Box(
                modifier = Modifier
                    .size(84.dp)
                    .clip(CircleShape)
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(FoodGreen, FoodDarkGreen)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Restaurant,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(44.dp)
                )
            }

            Spacer(Modifier.height(20.dp))

            // Headline
            Text(
                text = "Welcome back",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = "Log in to manage your restaurant",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(32.dp))

            // Form card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 2.dp,
                shadowElevation = 6.dp
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    // Email Field
                    OutlinedTextField(
                        value = email,
                        onValueChange = viewModel:: onEmailChange,
                        label = { Text("Email") },
                        leadingIcon = {
                            Icon(Icons.Filled.Email, contentDescription = null)
                        },
                        singleLine = true,
                        enabled = !isLoggingIn,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { passwordFocus.requestFocus() }
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(16.dp))

                    // Password Field
                    OutlinedTextField(
                        value = password,
                        onValueChange = viewModel::onPasswordChange,
                        label = { Text("Password") },
                        leadingIcon = {
                            Icon(Icons.Filled.Lock, contentDescription = null)
                        },
                        singleLine = true,
                        enabled = !isLoggingIn,
                        visualTransformation = if (passwordVisible) {
                            VisualTransformation.None
                        } else {
                            PasswordVisualTransformation()
                        },
                        trailingIcon = {
                            IconButton(onClick = viewModel::togglePasswordVisibility) {
                                Icon(
                                    imageVector = if (passwordVisible) {
                                        Icons.Filled.Visibility
                                    } else {
                                        Icons.Filled.VisibilityOff
                                    },
                                    contentDescription = if (passwordVisible) {
                                        "Hide password"
                                    } else {
                                        "Show password"
                                    }
                                )
                            }
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = {
                                focusManager.clearFocus()
                                viewModel.login()
                            }
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(passwordFocus)
                    )

                    // Animated error message
                    AnimatedVisibility(
                        visible = loginError != null,
                        enter = fadeIn() + slideInVertically { -it / 2 },
                        exit = fadeOut()
                    ) {
                        Text(
                            text = loginError.orEmpty(),
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(top = 12.dp)
                        )
                    }

                    Spacer(Modifier.height(20.dp))

                    // Primary login button
                    Button(
                        onClick = {
                            focusManager.clearFocus()
                            viewModel.login()
                        },
                        enabled = !isLoggingIn && email.isNotBlank() && password.isNotBlank(),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                    ) {
                        if (isLoggingIn) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )

                            Spacer(Modifier.width(10.dp))
                            Text(
                                text = "Logging in...",
                                fontWeight = FontWeight.SemiBold
                            )
                        } else {
                            Text(
                                text = "Log in",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // Signup link
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Don't have an account?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "Sign up",
                    style = MaterialTheme.typography.bodyMedium,
                    color = FoodGreen,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .clickable { onSignUpClick() }
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                )
            }
        }
    }
}