package com.example.skychat.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.skychat.data.WeatherData
import com.example.skychat.ui.components.HourlyForecast
import com.example.skychat.ui.components.WeatherDetails
import com.example.skychat.ui.theme.components.CurrentWeather
import com.example.skychat.viewmodel.WeatherUiState
import com.example.skychat.viewmodel.WeatherViewModel

@Composable
fun WeatherScreen(
    weatherViewModel: WeatherViewModel = viewModel()
) {
    // was: weatherViewModel.weather. Now we observe the whole screen state
    val uiState by weatherViewModel.uiState.collectAsStateWithLifecycle()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(listOf(Color(0xFF1565C0), Color(0xFF0D1B3D)))
            )
    ) {
        when (val state = uiState) {
            WeatherUiState.Loading -> LoadingContent()
            is WeatherUiState.Error -> ErrorContent(
                message = state.message,
                onRetry = { weatherViewModel.fetchWeather() }
            )
            is WeatherUiState.Success -> WeatherContent(
                weather = state.weather,
                isRefreshing = state.isRefreshing,
                onRefresh = { weatherViewModel.fetchWeather() }
            )
        }
    }
}

@Composable
private fun LoadingContent() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = Color.White)
    }
}

@Composable
private fun ErrorContent(message: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = message, color = Color.White, textAlign = TextAlign.Center)
        Spacer(Modifier.height(16.dp))
        Button(onClick = onRetry) { Text("Try again") }
    }
}

@Composable
private fun WeatherContent(
    weather: WeatherData,
    isRefreshing: Boolean,
    onRefresh: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        CurrentWeather(weather = weather)

        Button(onClick = onRefresh, enabled = !isRefreshing) {
            if (isRefreshing) {
                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                Spacer(Modifier.width(8.dp))
                Text("Refreshing…")
            } else {
                Text("Refresh")
            }
        }

        HourlyForecast(forecast = weather.hourlyForecast)
        WeatherDetails(weather = weather)
    }
}