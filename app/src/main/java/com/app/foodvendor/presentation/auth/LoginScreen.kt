// Defines the package where this login screen belongs.
package com.app.foodvendor.presentation.auth


// Imports Arrangement for positioning elements vertically.
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement

// Imports Column for arranging UI elements vertically.
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row

// Imports fillMaxSize so the screen can occupy the entire screen.
import androidx.compose.foundation.layout.fillMaxSize

// Imports fillMaxWidth so components can use the available width.
import androidx.compose.foundation.layout.fillMaxWidth

// Imports padding for adding space around UI components.
import androidx.compose.foundation.layout.padding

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

// Imports KeyboardType for selecting the appropriate keyboard.
import androidx.compose.ui.text.input.KeyboardType

// Imports the current Hilt Compose ViewModel function.
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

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

    // Column places the UI elements vertically.
    Column(

        // Makes the Column occupy the entire available screen.
        modifier = Modifier
            .fillMaxSize()

            // Adds 24dp of space around the screen content.
            .padding(24.dp),

        // Places the content in the vertical center of the screen.
        verticalArrangement = Arrangement.Center

    ) {
        // Displays the application name.
        Text(

            // Text displayed to the user.
            text = "Food Vendor",

            // Uses the large headline typography from the app theme.
            style = MaterialTheme.typography.headlineLarge,

            // Uses the application's green primary color.
            color = MaterialTheme.colorScheme.primary
        )

        // Displays the login heading.
        Text(

            // Text displayed to the user.
            text = "Vendor Login",

            // Uses the medium headline typography.
            style = MaterialTheme.typography.headlineMedium,

            // Adds 8dp of space above the heading.
            modifier = Modifier.padding(top = 8.dp)
        )

        // Displays information explaining the purpose of the screen.
        Text(

            // Description shown below the heading.
            text = "Log in to manage your restaurant.",

            // Uses normal body typography.
            style = MaterialTheme.typography.bodyLarge,

            // Adds space above the description.
            modifier = Modifier.padding(top = 8.dp)
        )

        // Creates the email input field.
        OutlinedTextField(

            // Displays the current email from the ViewModel.
            value = email,

            // Sends every email change back to the ViewModel.
            onValueChange = viewModel::onEmailChange,

            // Displays "Email" as the field label.
            label = {

                // Displays the label text.
                Text("Email")
            },

            // Keeps the email on one line.
            singleLine = true,

            // Tells Android that this field contains an email address.
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),

            // Makes the email field use the full available width.
            modifier = Modifier
                .fillMaxWidth()

                // Adds 24dp of space above the email field.
                .padding(top = 24.dp)
        )

        // Creates the password input field.
        OutlinedTextField(

            // Displays the current password from the ViewModel.
            value = password,

            // Sends every password change back to the ViewModel.
            onValueChange = viewModel::onPasswordChange,

            // Displays "Password" as the field label.
            label = {

                // Displays the password label.
                Text("Password")
            },

            // Keeps the password on one line.
            singleLine = true,

            // Determines whether the password is hidden or visible.
            visualTransformation = if (passwordVisible) {

                // Shows the actual password characters.
                VisualTransformation.None

            } else {

                // Replaces password characters with dots.
                PasswordVisualTransformation()
            },


            // Creates the eye button on the right side of the password field.
            trailingIcon = {

                // Creates a clickable icon button.
                IconButton(

                    // Calls the ViewModel when the user taps the eye icon.
                    onClick = viewModel::togglePasswordVisibility

                ) {

                    // Displays the correct icon based on password visibility.
                    Icon(
                        imageVector = if (passwordVisible) {

                            // Eye icon.
                            Icons.Default.Visibility

                        } else {

                            // Crossed-out eye icon.
                            Icons.Default.VisibilityOff
                        },

                        // Provides an accessibility description.
                        // TalkBack can read this description to the user.
                        contentDescription = if (passwordVisible) {

                            // Description when password is visible.
                            "Hide password"

                        } else {

                            // Description when password is hidden.
                            "Show password"
                        }
                    )
                }
            },

            // Makes the password field use the full available width.
            modifier = Modifier
                .fillMaxWidth()

                // Adds 16dp of space above the password field.
                .padding(top = 16.dp)
        )

        // Only displays the error when loginError is not null.
        if (loginError != null) {

            // Displays the login error.
            Text(

                // Displays the error message.
                text = loginError ?: "",

                // Uses Material 3's error color.
                color = MaterialTheme.colorScheme.error,

                // Uses normal body typography.
                style = MaterialTheme.typography.bodyMedium,

                // Adds 8dp of space above the error.
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        // Creates the login button.
        Button(

            // Calls the ViewModel's login function when clicked.
            onClick = viewModel::login,

            // Disables the button while login is running.
            enabled = !isLoggingIn,

            // Makes the button use the full available width.
            modifier = Modifier
                .fillMaxWidth()

                // Adds 24dp of space above the button.
                .padding(top = 24.dp)

        ) {

            // Displays text inside the button.
            Text(

                // Changes the text while login is running.
                text = if (isLoggingIn) {

                    // Text displayed during login.
                    "Logging in..."

                } else {

                    // Normal button text.
                    "Log in"
                }
            )
        }

        // Row containing the signup link
        Row(
            // Centers the row horizontally
            horizontalArrangement = Arrangement.Center,
            // Makes the row full width
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) {
            // Displays the first part of the message
            Text(
                text = "Don't have an account? "
            )
            // Displays the clickable login text
            Text(
                // Text displayed to the user
                text = "Sign up",
                // Uses the primary application color
                color = MaterialTheme.colorScheme.primary,

                // Makes the text clickable
                modifier = Modifier.clickable {
                    // Calls the navigation callback
                    onSignUpClick()
                }
            )
        }
    }
}