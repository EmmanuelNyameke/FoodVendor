package com.app.foodvendor.presentation.analytics

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.foodvendor.domain.model.SessionState
import com.app.foodvendor.presentation.analytics.components.AnalyticsChartCard
import com.app.foodvendor.presentation.analytics.components.AnalyticsKpiGrid
import com.app.foodvendor.presentation.analytics.components.AnalyticsPeriodSelector
import com.app.foodvendor.presentation.analytics.components.BusinessInsightsCard
import com.app.foodvendor.presentation.analytics.components.OrderPerformanceCard
import com.app.foodvendor.presentation.analytics.components.TopFoodsCard

@Composable
fun AnalyticsScreen(
    session: SessionState.LoggedIn,
    viewModel: AnalyticsViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Start observing analytics for the logged-in vendor.
    LaunchedEffect(session.vendorId) {
        viewModel.startObserving(
            vendorId = session.vendorId
        )
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 20.dp)
    ) {
        Text(
            text = "Analytics",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Understand your restaurant performance.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(20.dp))

        AnalyticsPeriodSelector(
            selectedPeriod = uiState.selectedPeriod,
            onPeriodSelected = viewModel::selectPeriod
        )

        Spacer(modifier = Modifier.height(20.dp))

        AnalyticsKpiGrid(uiState = uiState)

        Spacer(modifier = Modifier.height(20.dp))

        AnalyticsChartCard(
            title = "Revenue",
            subtitle = "Order volume over time",
            points = uiState.orderPoints,
            isCurrency = false
        )

        Spacer(modifier = Modifier.height(20.dp))

        OrderPerformanceCard(uiState = uiState)

        Spacer(modifier = Modifier.height(20.dp))

        TopFoodsCard(foods = uiState.topFoods)

        Spacer(modifier = Modifier.height(20.dp))

        BusinessInsightsCard(insights = uiState.insights)

        Spacer(modifier = Modifier.height(24.dp))
    }
}