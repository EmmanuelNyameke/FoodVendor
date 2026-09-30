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

// Imports Migration
import androidx.room.migration.Migration

// Imports SupportSQLiteDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.app.foodvendor.data.local.entity.FoodEntity

// Imports our vendor entity
import com.app.foodvendor.data.local.entity.VendorEntity
// Imports our order entity
import com.app.foodvendor.data.local.entity.OrderEntity
import com.app.foodvendor.data.local.entity.OrderItemEntity

// Defines the Room database
@Database(
    // Lists every entity belonging to this database
    entities = [VendorEntity::class, OrderEntity::class, FoodEntity::class, OrderItemEntity::class],

    // Database version starts at one but now upgraded to two due to the OrderEntity. Going to 3 due to the food entity, now new to 4, now new to 5, now new to 6
    version = 6,

    // Prevents exporting the database schema
    exportSchema = false
)

abstract class FoodVendorDatabase : RoomDatabase() {
    // Gives the application access to the vendor DAO
    abstract fun vendorDao(): VendorDao

    // Give the application access to the order DAO
    abstract fun orderDao(): OrderDao

    // Give the application access to the food DAO
    abstract fun foodDao(): FoodDao

    companion object {
        // Database name stored on the device
        private const val DATABASE_NAME = "food_vendor_database"

        // Migration from database version 1 to version 2
        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                // Adds the isOpen column to the existing vendors table
                db.execSQL("""ALTER TABLE vendors ADD COLUMN isOpen INTEGER NOT NULL DEFAULT 1""".trimIndent())

                // Creates the orders table
                db.execSQL("""CREATE TABLE IF NOT EXISTS orders (
                    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    vendorId INTEGER NOT NULL,
                    customerName TEXT NOT NULL,
                    amount REAL NOT NULL,
                    status TEXT NOT NULL,
                    createdAt INTEGER NOT NULL
                    )
                """.trimIndent())
            }
        }

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                        CREATE TABLE IF NOT EXISTS foods (
                            id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                            vendorId INTEGER NOT NULL,
                            name TEXT NOT NULL,
                            category TEXT NOT NULL,
                            price REAL NOT NULL,
                            imageUrl TEXT,
                            isAvailable INTEGER NOT NULL DEFAULT 1
                        )
                    """.trimIndent()
                )
            }
        }

        // Migration from version 3 to 4 which creates the order_items table
        private val MIGRATION_3_4 =
            object : Migration(3, 4) {

                override fun migrate(
                    db: SupportSQLiteDatabase
                ) {

                    db.execSQL(
                        """
                        CREATE TABLE IF NOT EXISTS order_items (
                            id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                            orderId INTEGER NOT NULL,
                            foodId INTEGER NOT NULL,
                            foodName TEXT NOT NULL,
                            quantity INTEGER NOT NULL,
                            unitPrice REAL NOT NULL,
                            subTotal REAL NOT NULL
                        )
                        """.trimIndent()
                    )
                }
            }

        private val MIGRATION_4_5 = object : Migration(4, 5) {

            override fun migrate(
                db: SupportSQLiteDatabase
            ) {

                db.execSQL(
                    """
            ALTER TABLE foods
            ADD COLUMN description TEXT NOT NULL DEFAULT ''
            """
                )

                db.execSQL(
                    """
            ALTER TABLE foods
            ADD COLUMN preparationTimeMinutes INTEGER
            """
                )

                db.execSQL(
                    """
            ALTER TABLE foods
            ADD COLUMN createdAt INTEGER NOT NULL DEFAULT 0
            """
                )

                db.execSQL(
                    """
            ALTER TABLE foods
            ADD COLUMN updatedAt INTEGER NOT NULL DEFAULT 0
            """
                )
            }
        }

        private val MIGRATION_5_6 = object : Migration(5, 6) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                        ALTER TABLE order_items ADD COLUMN category TEXT NOT NULL DEFAULT
                    """.trimIndent()
                )
            }
        }

        // Creates the Room database instance
        fun create(context: Context): FoodVendorDatabase {
            // Builds and returns the Room database
            return Room.databaseBuilder(context, FoodVendorDatabase::class.java, DATABASE_NAME).addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5, MIGRATION_5_6).build()
        }
    }
}