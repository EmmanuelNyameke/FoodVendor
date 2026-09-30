package com.app.foodvendor.presentation.auth

// Allows us to arrange UI elements vertically
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background

// Allows us to arrange UI elements horizontally
import androidx.compose.foundation.layout.Row

// Creates a vertical column
import androidx.compose.foundation.layout.Column

// Makes the column fill the screen
import androidx.compose.foundation.layout.fillMaxSize

// Makes the text fields and buttons fill the available width
import androidx.compose.foundation.layout.fillMaxWidth

// Adds spacing around UI components
import androidx.compose.foundation.layout.padding

// Imports Material icons
import androidx.compose.material.icons.Icons

// Imports the normal eye icon
import androidx.compose.material.icons.filled.Visibility

// Imports the crossed-out eye icon
import androidx.compose.material.icons.filled.VisibilityOff

// Imports the Material 3 Button
import androidx.compose.material3.Button

// Imports Material 3 icon
import androidx.compose.material3.Icon

// Imports the clickable icon button
import androidx.compose.material3.IconButton

// Imports Material 3 theme
import androidx.compose.material3.MaterialTheme

// Imports the Material 3 OutlinedTextField
import androidx.compose.material3.OutlinedTextField

// Imports Material 3 Text
import androidx.compose.material3.Text

// Imports clickable text functionality
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions

// Imports Compose state collection
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState

// Allows the Kotlin "by" syntax
import androidx.compose.runtime.getValue

// Imports Modifier
import androidx.compose.ui.Modifier

// Imports dp spacing
import androidx.compose.ui.unit.dp

// Imports keyboard configuration
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Storefront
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

// Imports keyboard types
import androidx.compose.ui.text.input.KeyboardType

// Hides password characters
import androidx.compose.ui.text.input.PasswordVisualTransformation

// Shows password characters normally
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp

// Gets the ViewModel from Hilt
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.app.foodvendor.core.ui.theme.FoodDarkGreen
import com.app.foodvendor.core.ui.theme.FoodGreen
import com.app.foodvendor.core.ui.theme.FoodLightGreen

// Marks this function as a Compose UI function
@Composable
fun SignUpScreen(
    // Gets the existing AuthViewModel from Hilt
    viewModel: AuthViewModel = hiltViewModel(),

    // Called when the user wants to return  to login
    onLoginClick: () -> Unit
) {
    // Gets current business name
    val businessName by viewModel.businessName.collectAsState()

    // Gets the current registration email
    val email by viewModel.signUpEmail.collectAsState()

    // Gets the current registration password
    val password by viewModel.signUpPassword.collectAsState()

    // Gets the current confirmation password
    val confirmPassword by viewModel.confirmPassword.collectAsState()

    // Gets the registration password visibility
    val passwordVisible by viewModel.signUpPasswordVisible.collectAsState()

    // Gets confirmation password visibility
    val confirmPasswordVisible by viewModel.confirmPasswordVisible.collectAsState()

    // Gets registration loading state
    val isSigningUp by viewModel.isSigningUp.collectAsState()

    // Gets current registration error
    val signUpError by viewModel.signUpError.collectAsState()

    // Focus helpers
    val focusManager = LocalFocusManager.current
    val emailFocus = remember { FocusRequester() }
    val passwordFocus = remember { FocusRequester() }
    val confirmFocus = remember { FocusRequester() }
    val scrollState = rememberScrollState()

    // Password match state - only show once the user starts typing confirm
    val passwordsMatch = confirmPassword.isNotEmpty() && password == confirmPassword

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
                text = "Create your account",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(6.dp))

            Text(
                text = "Start managing your restaurant in minutes",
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
                    // Business name
                    OutlinedTextField(
                        value = businessName,
                        onValueChange = viewModel::onBusinessNameChange,
                        label = { Text("Business name") },
                        leadingIcon = {
                            Icon(Icons.Filled.Storefront, contentDescription = null)
                        },
                        singleLine = true,
                        enabled = !isSigningUp,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { emailFocus.requestFocus() }
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(16.dp))

                    // Email
                    OutlinedTextField(
                        value = email,
                        onValueChange = viewModel::onSignUpEmailChange,
                        label = { Text("Email") },
                        leadingIcon = {Icon(Icons.Filled.Email, contentDescription = null)},
                        singleLine = true,
                        enabled = !isSigningUp,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { passwordFocus.requestFocus() }
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(emailFocus)
                    )

                    Spacer(Modifier.height(16.dp))

                    // Password
                    OutlinedTextField(
                        value = password,
                        onValueChange = viewModel::onSignUpPasswordChange,
                        label = { Text("Password") },
                        leadingIcon = {
                            Icon(Icons.Filled.Lock, contentDescription = null)
                        },
                        singleLine = true,
                        enabled = !isSigningUp,
                        visualTransformation = if (passwordVisible) {
                            VisualTransformation.None
                        } else {
                            PasswordVisualTransformation()
                        },
                        trailingIcon = {
                            IconButton(onClick = viewModel::toggleSignUpPasswordVisibility) {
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
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { confirmFocus.requestFocus() }
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(passwordFocus)
                    )

                    Spacer(Modifier.height(16.dp))

                    // Confirm password
                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = viewModel::onConfirmPasswordChange,
                        label = { Text("Confirm password") },
                        leadingIcon = {Icon(Icons.Filled.Lock, contentDescription = null)},
                        singleLine = true,
                        enabled = !isSigningUp,
                        // Green check to appear inline once passwords match
                        trailingIcon = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                if (passwordsMatch) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = "Passwords match",
                                        tint = FoodGreen,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(Modifier.width(4.dp))
                                }
                                IconButton(
                                    onClick = viewModel::toggleConfirmPasswordVisibility
                                ) {
                                    Icon(
                                        imageVector = if (confirmPasswordVisible) {
                                            Icons.Filled.Visibility
                                        } else {
                                            Icons.Filled.VisibilityOff
                                        },
                                        contentDescription = if (confirmPasswordVisible) {
                                            "Hide password"
                                        } else {
                                            "Show password"
                                        }
                                    )
                                }
                            }
                        },
                        visualTransformation = if (confirmPasswordVisible) {
                            VisualTransformation.None
                        } else {
                            PasswordVisualTransformation()
                        },
                        isError = confirmPassword.isNotEmpty() && !passwordsMatch,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = {
                                focusManager.clearFocus()
                                viewModel.register()
                            }
                        ),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .focusRequester(confirmFocus)
                    )

                    // Inline password mismatch hint
                    AnimatedVisibility(
                        visible = confirmPassword.isNotEmpty() && !passwordsMatch,
                        enter = fadeIn() + slideInVertically { -it / 2 },
                        exit = fadeOut()
                    ) {
                        Text(
                            text = "Passwords do not match",
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(top = 8.dp, start = 4.dp)
                        )
                    }

                    // Animated sign-up error from ViewModel
                    AnimatedVisibility(
                        visible = signUpError != null,
                        enter = fadeIn() + slideInVertically { -it / 2 },
                        exit = fadeOut()
                    ) {
                        Text(
                            text = signUpError.orEmpty(),
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(top = 12.dp)
                        )
                    }

                    Spacer(Modifier.height(20.dp))

                    // Create account button
                    Button(
                        onClick = {
                            focusManager.clearFocus()
                            viewModel.register()
                        },
                        // Only enable when the form is complete and matches
                        enabled = !isSigningUp && businessName.isNotBlank() && email.isNotBlank() && password.isNotBlank() && passwordsMatch,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                    ) {
                        if (isSigningUp) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Spacer(Modifier.width(10.dp))

                            Text(
                                text = "Creating Account...",
                                fontWeight = FontWeight.SemiBold
                            )
                        } else {
                            Text(
                                text = "Create Account",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(24.dp))

            // Login link
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Already have an account?",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )

                Spacer(Modifier.width(6.dp))
                Text(
                    text = "Log in",
                    style = MaterialTheme.typography.bodyMedium,
                    color = FoodGreen,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .clickable { onLoginClick() }
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                )
            }
        }
    }
}