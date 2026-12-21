package com.example.skychat.viewmodel

import com.example.skychat.data.WeatherData

sealed interface WeatherUiState {
    data object Loading : WeatherUiState

    data class Success(
        val weather: WeatherData,
        val isRefreshing: Boolean = false
    ) : WeatherUiState

    data class Error(val message: String) : WeatherUiState
}