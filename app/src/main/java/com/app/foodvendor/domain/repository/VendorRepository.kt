package com.app.foodvendor.domain.repository

import com.app.foodvendor.data.local.entity.VendorEntity
import kotlinx.coroutines.flow.Flow

interface VendorRepository {
    // Observes the vendor's current information
    fun observeVendor(vendorId: Long): Flow<VendorEntity?>

    // Changes the restaurant open/closed state
    suspend fun updateOpenStatus(vendorId: Long, isOpen: Boolean)
}
