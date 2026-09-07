// Defines the database package
package com.app.foodvendor.data.local.database

// Imports Android's application context
import android.content.Context

// Imports Room's database class
import androidx.room.Database

// Imports Room's database builder
import androidx.room.Room

// Imports RoomDatabase
import androidx.room.RoomDatabase

// Imports our vendor entity
import com.app.foodvendor.data.local.entity.VendorEntity

// Defines the Room database
@Database(
    // Lists every entity belonging to this database
    entities = [VendorEntity::class],

    // Database version starts at one
    version = 1,

    // Prevents exporting the database schema
    exportSchema = false
)

abstract class FoodVendorDatabase : RoomDatabase() {
    // Gives the application access to the vendor DAO
    abstract fun vendorDao(): VendorDao

    companion object {
        // Database name stored on the device
        private const val DATABASE_NAME = "food_vendor_database"

        // Creates the Room database instance
        fun create(context: Context): FoodVendorDatabase {
            // Builds and returns the Room database
            return Room.databaseBuilder(context, FoodVendorDatabase::class.java, DATABASE_NAME).build()
        }
    }
}