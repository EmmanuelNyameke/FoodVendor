package com.app.foodvendor.domain.usecase

// Imports SessionState
import com.app.foodvendor.domain.model.SessionState

// Imports Flow
import kotlinx.coroutines.flow.Flow

// Imports repository
import com.app.foodvendor.domain.repository.AuthRepository

// Represents the session-observation operation
class ObserveSessionUseCase(
    // Provides authentication repository access
    private val repository: AuthRepository
) {
    // Observes the current session
    operator fun invoke(): Flow<SessionState> {
        // Returns the repository session flow
        return repository.observeSession()
    }
}