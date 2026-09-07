// Defines the repository implementation package
package com.app.foodvendor.data.repository

// Imports DAO
import com.app.foodvendor.data.local.database.VendorDao

// Imports database entity
import com.app.foodvendor.data.local.entity.VendorEntity

// Imports the password hashing utility
import com.app.foodvendor.data.security.PasswordHasher

// Imports DataStore
import com.app.foodvendor.core.datastore.SessionDataStore

// Imports domain model
import com.app.foodvendor.domain.model.SessionState
import com.app.foodvendor.domain.model.Vendor

// Imports repository interface
import com.app.foodvendor.domain.repository.AuthRepository

// Imports flow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Implements the authentication repository
class AuthRepositoryImpl(
    // Provides access to the vendor database
    private val vendorDao: VendorDao,

    // Provides persistent session storage
    private val sessionDataStore: SessionDataStore
) : AuthRepository {
    // Performs offline login
    override suspend fun login(email: String, password: String): Result<Vendor> {
        // Search for vendor using the email
        val vendor = vendorDao.getVendorByEmail(email.trim().lowercase())

        // Returns error when account does not exist
        if (vendor == null) {
            // Returns a failed result
            return Result.failure(IllegalArgumentException("Invalid email or password."))
        }

        // Hashes the supplied password
        val passwordHash = PasswordHasher.hash(password)

        // Checks whether the password matches
        if (vendor.passwordHash != passwordHash) {
            // Returns generic authentication error
            return Result.failure(IllegalArgumentException("Invalid email or password"))
        }

        // Checks whether vendor account is active
        if (!vendor.isActive) {
            // Prevents inactive vendors from logging in
            return Result.failure(IllegalArgumentException("The account is inactive"))
        }

        // Converts the database entity into a domain model
        val domainVendor = vendor.toDomain()

        // Saves the authenticated session
        sessionDataStore.saveSession(
            vendorId = domainVendor.id,
            businessName = domainVendor.businessName,
            email = domainVendor.email
        )

        // Returns the authenticated vendor
        return Result.success(domainVendor)
    }

    // Creates an offline vendor account
    override suspend fun register(
        businessName: String,
        email: String,
        password: String
    ): Result<Vendor> {
        // Normalizes the email address
        val normalizedEmail = email.trim().lowercase()

        // Checks whether email already exists
        val existingVendor = vendorDao.getVendorByEmail(normalizedEmail)

        // Prevents duplicate accounts
        if (existingVendor != null) {
            // Returns a registration error
            return Result.failure(IllegalArgumentException("Email already exists"))
        }

        // Creates a database entity
        val entity = VendorEntity(
            businessName = businessName.trim(),
            email = normalizedEmail,
            passwordHash = PasswordHasher.hash(password),
            isActive = true
        )

        // Inserts the vendor into Room
        val id = vendorDao.insertVendor(entity)

        // Creates domain model
        val vendor = Vendor(
            id = id,
            businessName = entity.businessName,
            email = entity.email
        )

        // Automatically logs the newly registered vendor in
        sessionDataStore.saveSession(
            vendorId = vendor.id,
            businessName = vendor.businessName,
            email = vendor.email
        )

        // Returns the newly created vendor
        return Result.success(vendor)
    }

    // Observes authentication state
    override fun observeSession(): Flow<SessionState> {
        // Converts DataStore information into SessionState
        return sessionDataStore.session.map { session ->
            // Checks whether a session exists
            if (!session.isLoggedIn) {
                // returns the logged-out state
                SessionState.LoggedOut
            } else {
                // Returns the logged-in state
                SessionState.LoggedIn(
                    vendorId = session.vendorId,
                    businessName = session.businessName,
                    email = session.email
                )
            }
        }
    }

    // Logs the vendor out
    override suspend fun logout() {
        // Removes the persistent session
        sessionDataStore.clearSession()
    }

    // Converts a Room entity into a domain model
    private fun VendorEntity.toDomain(): Vendor {
        // Returns the domain representation
        return Vendor(
            id= id,
            businessName = businessName,
            email = email
        )
    }
}