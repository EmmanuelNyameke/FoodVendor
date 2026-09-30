package com.app.foodvendor.data.repository

import android.icu.util.Calendar
import com.app.foodvendor.data.local.database.OrderDao
import com.app.foodvendor.domain.model.AnalyticsSummary
import com.app.foodvendor.domain.model.DailyAnalytics
import com.app.foodvendor.domain.repository.AnalyticsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

class AnalyticsRepositoryImpl(private val orderDao: OrderDao): AnalyticsRepository {
    override fun observeAnalyticsSummary(vendorId: Long): Flow<AnalyticsSummary> {
        val startOfDay = getStartOfDay()
        return combine(
            orderDao.observeTodayOrderCount(
                vendorId = vendorId,
                startOfDay = startOfDay
            ),
            orderDao.observePendingOrderCount(
                vendorId = vendorId,
                startOfDay = startOfDay
            ),
            orderDao.observeCompletedOrderCount(
                vendorId = vendorId,
                startOfDay = startOfDay
            ),
            orderDao.observeTodayRevenue(
                vendorId = vendorId,
                startOfDay = startOfDay
            )
        ) { todayOrders, pendingOrders, completedOrders, revenue ->
            AnalyticsSummary(
                todayOrders = todayOrders,
                pendingOrders = pendingOrders,
                completedOrders = completedOrders,
                todayRevenue = revenue
            )
        }
    }

    override suspend fun getWeeklyAnalytics(vendorId: Long): List<DailyAnalytics> {
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)

        val todayStart = calendar.timeInMillis

        val results = mutableListOf<DailyAnalytics>()

        for (daysAgo in 6 downTo 0) {
            val dayCalendar = Calendar.getInstance()

            dayCalendar.timeInMillis = todayStart

            dayCalendar.add(Calendar.DAY_OF_YEAR, -daysAgo)

            val startTime = dayCalendar.timeInMillis

            dayCalendar.add(Calendar.DAY_OF_YEAR, 1)

            val endTime = dayCalendar.timeInMillis

            val orderCount = orderDao.getOrderCountBetween(
                vendorId = vendorId,
                startTime = startTime,
                endTime = endTime
            )

            val revenue = orderDao.getRevenueBetween(
                vendorId = vendorId,
                startTime = startTime,
                endTime = endTime
            )

            results.add(
                DailyAnalytics(
                    date = startTime,
                    orderCount = orderCount,
                    revenue = revenue
                )
            )
        }
        return results
    }

    private fun getStartOfDay(): Long {
        val calendar = Calendar.getInstance()

        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        return calendar.timeInMillis
    }
}