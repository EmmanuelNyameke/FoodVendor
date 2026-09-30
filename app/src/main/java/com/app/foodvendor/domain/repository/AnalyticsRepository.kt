package com.app.foodvendor.domain.repository

import com.app.foodvendor.domain.model.AnalyticsSummary
import com.app.foodvendor.domain.model.DailyAnalytics
import kotlinx.coroutines.flow.Flow

interface AnalyticsRepository {
    fun observeAnalyticsSummary(vendorId: Long): Flow<AnalyticsSummary>
    suspend fun getWeeklyAnalytics(vendorId: Long): List<DailyAnalytics>
}