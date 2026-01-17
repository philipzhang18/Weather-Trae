package com.example.weatherapp.data.repository

import android.content.Context
import com.example.weatherapp.data.model.City
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.data.remote.WeatherApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

open class WeatherRepository(
    private val weatherApiService: WeatherApiService,
    private val context: Context
) {
    open suspend fun getWeather(city: City): Result<WeatherResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val response = weatherApiService.getWeather(city.latitude, city.longitude)
                Result.success(response)
            } catch (e: Exception) {
                val message = e.message ?: ""
                val errorMessage = when {
                    message.contains("Unable to resolve host") -> "网络连接失败：无法连接到服务器"
                    message.contains("timeout") -> "网络超时：请求超时"
                    message.contains("connection") -> "网络连接失败"
                    else -> "加载天气数据失败：${e.message}"
                }
                Result.failure(Exception(errorMessage))
            }
        }
    }
}
