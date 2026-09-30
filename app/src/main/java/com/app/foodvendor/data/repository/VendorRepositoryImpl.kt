package com.app.foodvendor.data.repository

import com.app.foodvendor.data.local.database.VendorDao
import com.app.foodvendor.data.local.entity.VendorEntity
import com.app.foodvendor.domain.repository.VendorRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class VendorRepositoryImpl @Inject constructor(private val vendorDao: VendorDao): VendorRepository {
    // Observe vendor information from Room
    override fun observeVendor(vendorId: Long): Flow<VendorEntity?> {
        return vendorDao.observeVendor(vendorId)
    }

    // Persist the open/closed state in Room
    override suspend fun updateOpenStatus(vendorId: Long, isOpen: Boolean) {
        vendorDao.updateOpenStatus(vendorId = vendorId, isOpen = isOpen)
    }
}