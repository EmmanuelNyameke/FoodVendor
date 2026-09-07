package com.app.foodvendor.domain.usecase

import com.app.foodvendor.domain.model.Vendor
import com.app.foodvendor.domain.repository.AuthRepository
import javax.inject.Inject

// Represents the business operation for creating a vendor account
class RegisterUseCase @Inject constructor(
    // Provides access to authentication operations
    private val repository: AuthRepository
) {
    // executes the registration operation
    suspend operator fun invoke(businessName: String, email: String, password: String): Result<Vendor> {
        // Delegates registration operation
        return repository.register(businessName = businessName, email = email, password = password)
    }
}