// Defines the use-case package
package com.app.foodvendor.domain.usecase

// Imports authentication repository
import com.app.foodvendor.domain.repository.AuthRepository

// Represents the logout business operation
class LogoutUseCase(
    // Provides authentication functionality
    private val repository: AuthRepository
) {
    // Executes logout
    suspend operator fun invoke() {
        // Delegates logout to the repository
        repository.logout()
    }
}