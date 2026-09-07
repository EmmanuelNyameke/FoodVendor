/** This interface file prevents the application from having random Boolean variables such as isLoggedIn, isLoading, hasSession, showLogin */

// Defines the domain model package
package com.app.foodvendor.domain.model

// Represents every possible authentication/session state
sealed interface SessionState {
    // Represents the moment when the application is checking the session
    data object Loading : SessionState

    // Represents a user who is not authenticated
    data object LoggedOut : SessionState

    // Represents an authenticated vendor
    data class LoggedIn(
        // Stores the authenticated vendor ID
        val vendorId: Long,

        // Stores the vendor business name
        val businessName: String,

        // Stores the vendor email address
        val email: String
    ) : SessionState
}