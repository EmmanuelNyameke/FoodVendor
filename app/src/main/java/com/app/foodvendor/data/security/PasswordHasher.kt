// Defines the security package
package com.app.foodvendor.data.security

// Imports MessageDigest for SHA-256 hashing
import java.security.MessageDigest

// Provides password hashing functionality
object PasswordHasher {
    // Hashes a password using SHA-256
    fun hash(password: String): String {
        // Creates a SHA-256 message digest
        val digest = MessageDigest.getInstance("SHA-256")

        // Converts the password into UTF-8 bytes
        val bytes = digest.digest(password.toByteArray(Charsets.UTF_8))

        // Converts the bytes into hexadecimal characters
        return bytes.joinToString("") { byte ->
            // Converts each byte to a two-character hexadecimal value
            "%02x".format(byte)
        }
    }
}