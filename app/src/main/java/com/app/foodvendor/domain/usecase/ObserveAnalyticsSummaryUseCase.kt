package com.app.foodvendor.domain.usecase

import com.app.foodvendor.domain.model.AnalyticsSummary
import com.app.foodvendor.domain.repository.AnalyticsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveAnalyticsSummaryUseCase @Inject constructor(private val repository: AnalyticsRepository) {
    operator fun invoke(vendorId: Long): Flow<AnalyticsSummary> {
        return repository.observeAnalyticsSummary(vendorId = vendorId)
    }
}