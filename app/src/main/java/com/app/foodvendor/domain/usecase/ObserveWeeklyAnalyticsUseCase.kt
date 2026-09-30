package com.app.foodvendor.domain.usecase

import com.app.foodvendor.domain.model.DailyAnalytics
import com.app.foodvendor.domain.repository.AnalyticsRepository
import javax.inject.Inject

class ObserveWeeklyAnalyticsUseCase @Inject constructor(private val repository: AnalyticsRepository) {
    suspend operator fun invoke(vendorId: Long): List<DailyAnalytics> {
        return repository.getWeeklyAnalytics(vendorId = vendorId)
    }
}