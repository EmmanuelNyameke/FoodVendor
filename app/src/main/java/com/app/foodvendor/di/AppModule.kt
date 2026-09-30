// Defines the dependency injection package
package com.app.foodvendor.di

// Imports Android Context
import android.content.Context

// Imports Room database
import com.app.foodvendor.data.local.database.FoodVendorDatabase

// Imports DAO
import com.app.foodvendor.data.local.database.VendorDao

// Imports DataStore
import com.app.foodvendor.core.datastore.SessionDataStore
import com.app.foodvendor.data.local.database.FoodDao
import com.app.foodvendor.data.local.database.OrderDao
import com.app.foodvendor.data.repository.AnalyticsRepositoryImpl

// Imports repository implementation
import com.app.foodvendor.data.repository.AuthRepositoryImpl
import com.app.foodvendor.data.repository.FoodRepositoryImpl
import com.app.foodvendor.data.repository.OrderRepositoryImpl
import com.app.foodvendor.data.repository.VendorRepositoryImpl
import com.app.foodvendor.domain.repository.AnalyticsRepository

// Imports repository implementation
import com.app.foodvendor.domain.repository.AuthRepository
import com.app.foodvendor.domain.repository.FoodRepository
import com.app.foodvendor.domain.repository.OrderRepository
import com.app.foodvendor.domain.repository.VendorRepository

// Imports Hilt module annotations
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

// Imports use cases
import com.app.foodvendor.domain.usecase.LoginUseCase
import com.app.foodvendor.domain.usecase.LogoutUseCase
import com.app.foodvendor.domain.usecase.ObserveSessionUseCase

// Imports Singleton
import javax.inject.Singleton

// Declares a Hilt dependency module
@Module

// Tells hilt that these dependencies live for application lifetime
@InstallIn(SingletonComponent::class)
object AppModule {
    // Creates Room Database
    @Provides
    @Singleton
    fun provideDatabase(
        // Injects the application context
        @ApplicationContext context: Context
    ): FoodVendorDatabase {
        // Creates the database
        return FoodVendorDatabase.create(context)
    }

    // Provides the VendorDao
    @Provides
    fun provideVendorDao(
        // Receives Room database
        database: FoodVendorDatabase
    ): VendorDao {
        // Returns Vendor DAO
        return database.vendorDao()
    }

    // Provides the OrderDao
    @Provides
    fun provideOrderDao(
        // Receives the Room database
        database: FoodVendorDatabase
    ): OrderDao {
        // Returns the Order DAO
        return database.orderDao()
    }

    // Provides the FoodDao
    @Provides
    fun provideFoodDao(
        // Receives the Room database
        database: FoodVendorDatabase
    ): FoodDao {
        return database.foodDao()
    }

    // Creates the session data store manager
    @Provides
    @Singleton
    fun provideSessionDataStore(
        // Injects the application context
        @ApplicationContext context: Context
    ): SessionDataStore {
        // Returns the DataStore manager
        return SessionDataStore(context)
    }

    // Provides the authentication repository
    @Provides
    @Singleton
    fun provideAuthRepository(
        // Provides the vendor DAO
        vendorDao: VendorDao,

        // Provides the session DataStore
        sessionDataStore: SessionDataStore
    ): AuthRepository {
        // Returns repository implementation
        return AuthRepositoryImpl(
            vendorDao = vendorDao,
            sessionDataStore = sessionDataStore
        )
    }

    // Creates login use case
    @Provides
    fun provideLoginUseCase(
        // Injects authentication repository
        repository: AuthRepository
    ): LoginUseCase {
        // Returns the login use case
        return LoginUseCase(repository)
    }

    // Creates the logout use case
    @Provides
    fun provideLogoutUseCase(
        // Injects the authentication repository
        repository: AuthRepository
    ): LogoutUseCase {
        // Returns the logout use case
        return LogoutUseCase(repository)
    }

    // Creates session observation use case
    @Provides
    fun provideObserveSessionUseCase(
        // Injects the authentication repository
        repository: AuthRepository
    ): ObserveSessionUseCase {
        // Returns the session observation use case
        return ObserveSessionUseCase(repository)
    }

    @Provides
    fun provideAnalyticsRepository(orderDao: OrderDao): AnalyticsRepository {
        return AnalyticsRepositoryImpl(orderDao = orderDao)
    }

    // Provides the food repository
    @Provides
    @Singleton
    fun provideFoodRepository(foodDao: FoodDao) : FoodRepository {
        return FoodRepositoryImpl(foodDao = foodDao)
    }

    // Provides the Order repository implementation
    @Provides
    fun provideOrderRepository(orderDao: OrderDao): OrderRepository {
        return OrderRepositoryImpl(orderDao = orderDao)
    }

    @Provides
    fun provideVendorRepository(vendorDao: VendorDao): VendorRepository {
        return VendorRepositoryImpl(vendorDao = vendorDao)
    }
}