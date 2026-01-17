package com.example.weatherapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class WeatherResponse(
    val current_weather: CurrentWeather,
    val hourly: Hourly,
    val daily: Daily,
    val timezone: String
)

@Serializable
data class CurrentWeather(
    val temperature: Double,
    val windspeed: Double,
    val winddirection: Double,
    val weathercode: Int,
    val time: String
)

@Serializable
data class Hourly(
    val time: List<String>,
    val temperature_2m: List<Double>,
    val precipitation: List<Double>,
    val windspeed_10m: List<Double>,
    val relativehumidity_2m: List<Double>,
    val apparent_temperature: List<Double>,
    val precipitation_probability: List<Int>
)

@Serializable
data class Daily(
    val time: List<String>,
    val weathercode: List<Int>,
    val temperature_2m_max: List<Double>,
    val temperature_2m_min: List<Double>,
    val precipitation_probability_max: List<Int>
)
