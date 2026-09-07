// Defines the use-case package
package com.app.foodvendor.domain.usecase

// Imports Vendor
import com.app.foodvendor.domain.model.Vendor

// Imports Authentication repository
import com.app.foodvendor.domain.repository.AuthRepository

// Represents the login business operation
class LoginUseCase(
    // Provides authentication functionality
    private val repository: AuthRepository
) {
    // Executes the login operation
    suspend operator fun invoke(email: String, password: String): Result<Vendor> {
        // Delegates login to the repository
        return repository.login(email = email, password = password)
    }
}