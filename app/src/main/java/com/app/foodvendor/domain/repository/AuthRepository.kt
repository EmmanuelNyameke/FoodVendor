// Defines the repository interface package
package com.app.foodvendor.domain.repository

// Imports Flow
import kotlinx.coroutines.flow.Flow

// Imports domain models
import com.app.foodvendor.domain.model.SessionState
import com.app.foodvendor.domain.model.Vendor

// Defines authentication operations
interface AuthRepository {
    // Performs local login
    suspend fun login(email: String, password: String): Result<Vendor>

    // Creates a local vendor account
    suspend fun register(businessName: String, email: String, password: String): Result<Vendor>

    // Observes the current authentication session
    fun observeSession(): Flow<SessionState>

    // Logs the current vendor out
    suspend fun logout()
}