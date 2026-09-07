package com.app.foodvendor.presentation.auth

// Allows us to arrange UI elements vertically
import androidx.compose.foundation.layout.Arrangement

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

// Imports keyboard types
import androidx.compose.ui.text.input.KeyboardType

// Hides password characters
import androidx.compose.ui.text.input.PasswordVisualTransformation

// Shows password characters normally
import androidx.compose.ui.text.input.VisualTransformation

// Gets the ViewModel from Hilt
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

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

    // Places all registration components vertically
    Column(
        // Makes the screen occupy the entire available space
        modifier = Modifier.fillMaxSize().padding(24.dp),
        // Places the registration form in the center
        verticalArrangement = Arrangement.Center
    ) {
        // Displays the application name
        Text(
            text = "Food Vendor",
            // Uses the large headline style
            style = MaterialTheme.typography.headlineLarge,
            // Uses the application's primary green color
            color = MaterialTheme.colorScheme.primary
        )

        // Displays the registration heading
        Text(
            text = "Create Your Account",
            // Uses the medium headline style
            style = MaterialTheme.typography.headlineMedium,

            // Adds space above the heading
            modifier = Modifier.padding(top = 8.dp)
        )

        // Displays an explanation below the heading
        Text(
            text = "Create an account to manage your restaurant.",
            // Uses normal body text
            style = MaterialTheme.typography.bodyLarge,
            // Adds space above the description
            modifier = Modifier.padding(top = 8.dp)
        )

        // Business name field
        OutlinedTextField(
            // Displays the current business name
            value = businessName,
            // Sends changes to the ViewModel
            onValueChange = viewModel::onBusinessNameChange,
            // Displays the field label
            label = {
                Text("Business Name")
            },
            // Keeps the field on one line
            singleLine = true,
            // Uses the entire available width
            modifier = Modifier.fillMaxWidth().padding(top = 24.dp)
        )
        // Email field
        OutlinedTextField(
            // Displays the current email
            value = email,
            // Sends changes to the ViewModel
            onValueChange = viewModel::onSignUpEmailChange,
            // Displays the field label
            label = {
                Text("Email")
            },
            // Keeps the field on one line
            singleLine = true,
            // Shows an email keyboard
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),

            // Uses the available width
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        )

        // Password field
        OutlinedTextField(
            // Displays the current password
            value = password,
            // Sends password changes to the ViewModel
            onValueChange = viewModel::onSignUpPasswordChange,

            // Displays the field label
            label = {
                Text("Password")
            },
            // Keeps the field on one line
            singleLine = true,

            // Hides or shows the password
            visualTransformation = if (passwordVisible) {
                // Shows the password
                VisualTransformation.None
            } else {
                // Hides the password
                PasswordVisualTransformation()
            },

            // Creates the eye button
            trailingIcon = {
                // Makes the eye clickable
                IconButton(
                    onClick = viewModel::toggleSignUpPasswordVisibility
                ) {
                    // Displays the appropriate eye icon
                    Icon(
                        // Chooses the icon based on visibility
                        imageVector = if (passwordVisible) {
                            Icons.Default.Visibility
                        } else {
                            Icons.Default.VisibilityOff
                        },

                        // Accessibility description
                        contentDescription = if (passwordVisible) {
                            "Hide password"
                        } else {
                            "Show password"
                        }
                    )
                }
            },

            // Uses the available width
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        )

        // Confirm password field
        OutlinedTextField(
            // Displays the confirmation password
            value = confirmPassword,
            // Sends changes to the ViewModel
            onValueChange = viewModel::onConfirmPasswordChange,
            // Displays the field label
            label = {
                Text("Confirm password")
            },
            // Keeps the field on one line
            singleLine = true,

            // Hides or shows the confirmation password
            visualTransformation = if (confirmPasswordVisible) {
                // Shows the password
                VisualTransformation.None
            } else {
                // Hides the password
                PasswordVisualTransformation()
            },

            // Creates the visibility button
            trailingIcon = {
                // Makes the icon clickable
                IconButton(
                    onClick = viewModel::toggleConfirmPasswordVisibility
                ) {
                    // Displays the appropriate icon
                    Icon(
                        // Chooses the icon based on visibility
                        imageVector = if (confirmPasswordVisible) {
                            Icons.Default.Visibility
                        } else {
                            Icons.Default.VisibilityOff
                        },

                        // Accessibility description
                        contentDescription = if (confirmPasswordVisible) {
                            "Hide password"
                        } else {
                            "Show password"
                        }
                    )
                }
            },

            // Uses the available width
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        )

        // Displays an error when registration fails
        if (signUpError != null) {
            // Displays the error message
            Text(
                // Gets the error from the ViewModel
                text = signUpError ?: "",
                // Uses material's error color
                color = MaterialTheme.colorScheme.error,
                // Uses normal body typography
                style = MaterialTheme.typography.bodyMedium,
                // Adds space above the error
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Registration button
        Button(
            // Calls the existing registration function
            onClick = viewModel::register,
            // Prevents multiple registrations at once
            enabled = !isSigningUp,
            // Makes the button full width
            modifier = Modifier.fillMaxWidth().padding(top = 24.dp)
        ) {
            // Displays the appropriate button text
            Text(
                text = if (isSigningUp) {
                    "Creating account..."
                } else {
                    "Create account"
                }
            )
        }

        // Row containing the login link
        Row(
            // Centers the row horizontally
            horizontalArrangement = Arrangement.Center,
            // Makes the row full width
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) {
            // Displays the first part of the message
            Text(
                text = "Already have an account? "
            )
            // Displays the clickable login text
            Text(
                // Text displayed to the user
                text = "Log in",
                // Uses the primary application color
                color = MaterialTheme.colorScheme.primary,

                // Makes the text clickable
                modifier = Modifier.clickable {
                    // Calls the navigation callback
                    onLoginClick()
                }
            )
        }
    }
}