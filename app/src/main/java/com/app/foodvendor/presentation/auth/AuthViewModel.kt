// Defines the authentication presentation package
package com.app.foodvendor.presentation.auth

// Imports ViewModel
import androidx.lifecycle.ViewModel

// Imports ViewModel scope
import androidx.lifecycle.viewModelScope

// Imports Hilt ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel

// Imports mutable state
import kotlinx.coroutines.flow.MutableStateFlow

// Imports StateFlow
import kotlinx.coroutines.flow.StateFlow

// Imports read-only StateFlow
import kotlinx.coroutines.flow.asStateFlow

// Imports state updates
import kotlinx.coroutines.flow.update

// Imports coroutine launching
import kotlinx.coroutines.launch

// Imports SessionState
import com.app.foodvendor.domain.model.SessionState

// Imports use cases
import com.app.foodvendor.domain.usecase.LoginUseCase
import com.app.foodvendor.domain.usecase.LogoutUseCase
import com.app.foodvendor.domain.usecase.ObserveSessionUseCase
import com.app.foodvendor.domain.usecase.RegisterUseCase

// Imports javax injection
import javax.inject.Inject

// Tells Hilt to create this ViewModel
@HiltViewModel
class AuthViewModel @Inject constructor(
    // Provides the login operation
    private val loginUseCase: LoginUseCase,

    // Handles vendor registration
    private val registerUseCase: RegisterUseCase,

    // Provides the logout operation
    private val logoutUseCase: LogoutUseCase,

    // Provides the session observation operation
    observeSessionUseCase: ObserveSessionUseCase
): ViewModel() {
    // Holds the email currently entered by the vendor
    private val _email = MutableStateFlow("")

    // Exposes email as read-only state
    val email: StateFlow<String> = _email.asStateFlow()

    // Holds the password currently entered by the vendor
    private val _password = MutableStateFlow("")

    // Exposes password as read-only state
    val password: StateFlow<String> = _password.asStateFlow()

    // Controls password visibility
    private val _passwordVisible = MutableStateFlow(false)

    // Exposes password visibility
    val passwordVisible: StateFlow<Boolean> = _passwordVisible.asStateFlow()

    // Holds the current authentication state
    private val _sessionState = MutableStateFlow<SessionState>(SessionState.Loading)

    // Exposes authentication state as read-only
    val sessionState: StateFlow<SessionState> = _sessionState.asStateFlow()

    // Indicates whether login is currently running
    private val _isLoggingIn = MutableStateFlow(false)

    // Exposes login loading state
    val isLoggingIn: StateFlow<Boolean> = _isLoggingIn.asStateFlow()

    // Holds a login error message
    private val _loginError = MutableStateFlow<String?>(null)

    // Exposes login error
    val loginError: StateFlow<String?> = _loginError.asStateFlow()

    // Holds the business name entered during registration
    private val _businessName = MutableStateFlow("")

    // Exposes the business name as read-only state
    val businessName: StateFlow<String> = _businessName.asStateFlow()

    // Holds the registration email
    private val _signUpEmail = MutableStateFlow("")

    // Exposes the registration email
    val signUpEmail: StateFlow<String> = _signUpEmail.asStateFlow()

    // Holds the registration password
    private val _signUpPassword = MutableStateFlow("")

    // Exposes the registration password
    val signUpPassword: StateFlow<String> = _signUpPassword.asStateFlow()

    // Holds the password confirmation
    private val _confirmPassword = MutableStateFlow("")

    // Exposes the password confirmation
    val confirmPassword: StateFlow<String> = _confirmPassword.asStateFlow()

    // Controls registration password visibility
    private val _signUpPasswordVisible = MutableStateFlow(false)

    // Exposes registration password visibility
    val signUpPasswordVisible: StateFlow<Boolean> = _signUpPasswordVisible.asStateFlow()

    // Controls confirmation password visibility
    private val _confirmPasswordVisible = MutableStateFlow(false)

    // Exposes confirmation password visibility
    val confirmPasswordVisible: StateFlow<Boolean> = _confirmPasswordVisible.asStateFlow()

    // Indicates whether registration is currently running
    private val _isSigningUp = MutableStateFlow(false)

    // Exposes registration loading state
    val isSigningUp: StateFlow<Boolean> = _isSigningUp.asStateFlow()

    // Holds registration errors
    private val _signUpError = MutableStateFlow<String?>(null)

    // Exposes registration errors
    val signUpError: StateFlow<String?> = _signUpError.asStateFlow()

    // Observes the persisted authentication session
    init {
        // Starts collecting the session flow
        viewModelScope.launch {
            // Collects session changes continuously
            observeSessionUseCase().collect { state ->
                // Updates the current session state
                _sessionState.value = state
            }
        }
    }

    // Updates the business name
    fun onBusinessNameChange(value: String) {
        _businessName.value = value
        _signUpError.value = null
    }

    // Updates the registration email
    fun onSignUpEmailChange(value: String) {
        _signUpEmail.value = value
        _signUpError.value = null
    }

    // Updates the registration password
    fun onSignUpPasswordChange(value: String) {
        _signUpPassword.value = value
        _signUpError.value = null
    }

    // Updates the confirmation password
    fun onConfirmPasswordChange(value: String) {
        _confirmPassword.value = value
        _signUpError.value = null
    }

    // Toggles registration password visibility
    fun toggleSignUpPasswordVisibility() {
        _signUpPasswordVisible.update { !it }
    }

    // Toggles confirmation password visibility
    fun toggleConfirmPasswordVisibility() {
        _confirmPasswordVisible.update { !it }
    }

    // Creates a new vendor account
    fun register() {
        // Gets the current business name
        val currentBusinessName = businessName.value.trim()

        // Gets the current email
        val currentEmail = signUpEmail.value.trim()

        // Gets the current password
        val currentPassword = signUpPassword.value

        // Gets the confirmation password
        val currentConfirmPassword = confirmPassword.value

        // Validate business name
        if (currentBusinessName.isBlank()) {
            _signUpError.value = "Business name is required."
            return
        }

        // Validate email
        if (!isValidEmail(currentEmail)) {
            _signUpError.value = "Enter a valid email address."
            return
        }

        // Validate password length
        if (currentPassword.length < 8) {
            _signUpError.value = "Password must contain at least 8 characters."
            return
        }

        // Make sure passwords match
        if (currentPassword != currentConfirmPassword) {
            _signUpError.value = "Passwords do not match."
            return
        }

        // Start registration loading state
        _isSigningUp.value = true

        // Remove any previous error
        _signUpError.value = null

        // Execute registration in a coroutine
        viewModelScope.launch {
            // Calls the existing RegisterUseCase
            val result = registerUseCase(businessName = currentBusinessName, email = currentEmail, password = currentPassword)

            // Registration has finished
            _isSigningUp.value = false

            // Handle a failed registration
            result.onFailure { error ->
                _signUpError.value = error.message ?: "Registration failed."
            }
        }
    }

    // Updates the email
    fun onEmailChange(value: String) {
        // Stores the new email value
        _email.value = value

        // Removes the previous error
        _loginError.value = null
    }

    // Updates the password
    fun onPasswordChange(value: String) {
        // Stores the new password
        _password.value = value

        // Removes the previous error
        _loginError.value = null
    }

    // Toggles password visibility
    fun togglePasswordVisibility() {
        // Reverses the current visibility state
        _passwordVisible.update { !it }
    }

    // Performs login validation and authentication
    fun login() {
        // Removes unnecessary spaces from the email
        val currentEmail = email.value.trim()

        // Reads the current password
        val currentPassword = password.value

        // Validates the email
        if (!isValidEmail(currentEmail)) {
            // Displays an email validation error
            _loginError.value = "Enter a valid email address."

            // Stops the login operation
            return
        }

        // Validates password length
        if (currentPassword.length < 8) {
            // Displays the password validation error
            _loginError.value = "Password must contain at least 8 characters."
            // Stops the login operation
            return
        }

        // Starts the loading state
        _isLoggingIn.value = true

        // Removes old errors
        _loginError.value = null

        // Runs authentication using a coroutine
        viewModelScope.launch {
            // Executes the login use case
            val result = loginUseCase(email = currentEmail, password = currentPassword)

            // Stops the loading state
            _isLoggingIn.value = false

            // Checks the result
            result.onFailure { error ->
                // Displays the authentication error
                _loginError.value = error.message ?: "Login failed."
            }
        }
    }

    // Performs logout
    fun logout() {
        // Starts a coroutine
        viewModelScope.launch {
            // Executes logout
            logoutUseCase()
        }
    }

    // Validates an email address
    private fun isValidEmail(email: String): Boolean {
        // Use Android's built-in email pattern
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }
}