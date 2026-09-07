// Defines the DAO package
package com.app.foodvendor.data.local.database

// Imports Room's DAO annotation
import androidx.room.Dao

// Imports Room's insert annotation
import androidx.room.Insert

// Imports Room's query annotation
import androidx.room.Query

// Imports the vendor database entity
import com.app.foodvendor.data.local.entity.VendorEntity

// Imports Flow for observing database changes
import kotlinx.coroutines.flow.Flow

// Marks this interface as a Room Data Access Object (DAO)
@Dao
interface VendorDao {
    // Inserts a vendor account into the local database
    @Insert
    suspend fun insertVendor(vendor: VendorEntity): Long

    // Finds a vendor using the supplied email address
    @Query("SELECT * FROM vendors WHERE email = :email LIMIt 1")
    suspend fun getVendorByEmail(email: String): VendorEntity?

    // Finds a vendor using its database ID
    @Query("SELECT * FROM vendors WHERE id = :id LIMIT 1")
    fun observeVendorById(id: Long): Flow<VendorEntity?>
}