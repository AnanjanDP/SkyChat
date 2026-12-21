package com.example.skychat.data

import com.example.skychat.data.remote.ForecastResponse
import com.example.skychat.data.remote.NetworkModule
import com.example.skychat.data.remote.OpenMeteoApi
import kotlin.math.roundToInt

class WeatherRepository(
    private val api: OpenMeteoApi = NetworkModule.api
) {
    suspend fun getWeather(city: String, latitude: Double, longitude: Double): WeatherData {
        val response = api.getForecast(latitude = latitude, longitude = longitude)
        return response.toWeatherData(city)
    }
}

private fun ForecastResponse.toWeatherData(city: String): WeatherData {
    val currentHour = current.time.take(13)                 // "2026-12-21T10:45" -> "2026-12-21T10"
    val start = hourly.time.indexOfFirst { it.startsWith(currentHour) }.coerceAtLeast(0)
    val end = minOf(start + 6, hourly.time.size)

    val nextHours = (start until end).map { i ->
        HourlyWeather(
            time = if (i == start) "Now" else formatHour(hourly.time[i]),
            temperature = hourly.temperature[i].roundToInt()
        )
    }

    return WeatherData(
        city = city,
        temperature = current.temperature.roundToInt(),
        condition = describeWeatherCode(current.weatherCode),
        high = daily.max.first().roundToInt(),
        low = daily.min.first().roundToInt(),
        humidity = current.humidity,
        windSpeed = current.windSpeed.roundToInt(),
        feelsLike = current.feelsLike.roundToInt(),
        hourlyForecast = nextHours
    )
}


private fun formatHour(isoTime: String): String {
    val hour24 = isoTime.substring(11, 13).toInt()
    val hour12 = if (hour24 % 12 == 0) 12 else hour24 % 12
    val suffix = if (hour24 < 12) "AM" else "PM"
    return "$hour12 $suffix"
}

private fun describeWeatherCode(code: Int): String = when (code) {
    0 -> "Clear Sky"
    1 -> "Mainly Clear"
    2 -> "Partly Cloudy"
    3 -> "Overcast"
    45, 48 -> "Fog"
    in 51..57 -> "Drizzle"
    in 61..67 -> "Rain"
    in 71..77 -> "Snow"
    in 80..82 -> "Rain Showers"
    85, 86 -> "Snow Showers"
    in 95..99 -> "Thunderstorm"
    else -> "Unknown"
}