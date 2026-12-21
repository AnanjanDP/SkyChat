package com.example.skychat.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.skychat.data.WeatherRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    private var fetchJob: Job? = null

    init {
        fetchWeather()
    }

    fun fetchWeather(
        city: String = "Kolkata",
        latitude: Double = 22.5726,
        longitude: Double = 88.3639
    ) {
        fetchJob?.cancel()
        fetchJob = viewModelScope.launch {
            val current = _uiState.value
            _uiState.value =
                if (current is WeatherUiState.Success) current.copy(isRefreshing = true)
                else WeatherUiState.Loading

            try {
                val weather = repository.getWeather(city, latitude, longitude)
                _uiState.value = WeatherUiState.Success(weather)
            } catch (e: CancellationException) {
                throw e
            } catch (e: IOException) {
                _uiState.value = WeatherUiState.Error("No internet connection. Check your network and try again.")
            } catch (e: HttpException) {
                _uiState.value = WeatherUiState.Error("Weather service error (${e.code()}). Try again later.")
            } catch (e: Exception) {
                _uiState.value = WeatherUiState.Error(e.message ?: "Something went wrong")
            }
        }
    }
}