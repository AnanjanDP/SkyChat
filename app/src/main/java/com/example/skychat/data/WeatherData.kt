package com.example.skychat.data

data class HourlyWeather(
    val time: String,
    val temperature : Int,
)

data class WeatherData(
    val city: String,
    val temperature: Int,
    val condition: String,
    val high: Int,
    val low: Int,
    val humidity: Int,
    val windSpeed: Int,
    val feelsLike: Int,
    val hourlyForecast: List<HourlyWeather>
)

object DummyWeatherData {
    val weather = WeatherData(
        city = "Indore",
        temperature = 28,
        condition = "Partly Cloudy",
        high = 31,
        low = 22,
        humidity = 65,
        windSpeed = 12,
        feelsLike = 30,

        hourlyForecast = listOf(
            HourlyWeather("Now", 28),
            HourlyWeather("2 PM", 29),
            HourlyWeather("3 PM", 30),
            HourlyWeather("4 PM", 28),
            HourlyWeather("5 PM", 26),
            HourlyWeather("6 PM", 25)
        )
    )
}