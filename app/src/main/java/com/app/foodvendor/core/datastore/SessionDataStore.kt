// Defines the DataStore package
package com.app.foodvendor.core.datastore

// Imports Android Context
import android.content.Context

// Imports DataStore
import androidx.datastore.preferences.core.Preferences

// Imports the boolean preference creator
import androidx.datastore.preferences.core.booleanPreferencesKey

// Imports the long preference creator
import androidx.datastore.preferences.core.longPreferencesKey

// Imports the string preference creator
import androidx.datastore.preferences.core.stringPreferencesKey

// Imports DataStore edit functionality
import androidx.datastore.preferences.core.edit

// Imports the preferences DataStore delegate
import androidx.datastore.preferences.preferencesDataStore

// Imports Flow
import kotlinx.coroutines.flow.Flow

// Imports map transformation
import kotlinx.coroutines.flow.map

// Creates a DataStore attached to the Context
private val Context.sessionDataStore by preferencesDataStore(name = "vendor_session")

// Manages persistent authentication session information
class SessionDataStore(
    // Stores the Android application context
    private val context: Context
) {
    // Creates the preference key for login status
    private val isLoggedInKey = booleanPreferencesKey("is_logged_in")

    // Creates the preference key for vendor ID
    private val vendorIdKey = longPreferencesKey("vendor_id")

    // Creates the preference key for business name
    private val businessNameKey = stringPreferencesKey("business_name")

    // Creates the preference key for email
    private val emailKey = stringPreferencesKey("email")

    // Observes the current stored session
    val session: Flow<SessionData> = context.sessionDataStore.data.map {
        // Creates a SessionData object from stored preferences
        preferences -> SessionData(
            isLoggedIn = preferences[isLoggedInKey] ?: false,
            vendorId = preferences[vendorIdKey] ?: 0L,
            businessName = preferences[businessNameKey] ?: "",
            email = preferences[emailKey] ?: ""
        )
    }

    // Saves the authenticated vendor session
    suspend fun saveSession(vendorId: Long, businessName: String, email: String) {
        // Opens a DataStore transaction
        context.sessionDataStore.edit { preferences ->
            // Marks the user as logged in
            preferences[isLoggedInKey] = true

            // Saves the vendor ID
            preferences[vendorIdKey] = vendorId

            // Saves the vendor business name
            preferences[businessNameKey] = businessName

            // Saves the vendor email
            preferences[emailKey] = email
        }
    }

    // Deletes the current session
    suspend fun clearSession() {
        // Opens a DataStore transaction
        context.sessionDataStore.edit { preferences ->
            // Remove all stored session information
            preferences.clear()
        }
    }
}

// Represents the information stored in DataStore
data class SessionData(
    // Indicates whether the vendor is logged in
    val isLoggedIn: Boolean,

    // Stores the vendor ID
    val vendorId: Long,

    // Stores the vendor business name
    val businessName: String,

    // Stores the vendor email
    val email: String
)