package com.example.weatherapp.ui.utils

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.BeachAccess
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Grain
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

object WeatherUtils {
    fun getWeatherDescription(weatherCode: Int): String {
        return when (weatherCode) {
            0 -> "晴"
            1, 2, 3 -> "多云"
            45, 48 -> "雾"
            51, 53, 55, 56, 57, 61, 63, 65, 66, 67, 80, 81, 82 -> "雨"
            71, 73, 75, 77, 85, 86 -> "雪"
            95, 96, 99 -> "雷暴"
            else -> "未知"
        }
    }

    @Composable
    fun WeatherIcon(weatherCode: Int, modifier: Modifier = Modifier) {
        val icon = when (weatherCode) {
            0 -> Icons.Default.WbSunny
            1, 2, 3 -> Icons.Default.Cloud
            45, 48 -> Icons.Default.Grain
            51, 53, 55, 56, 57, 61, 63, 65, 66, 67, 80, 81, 82 -> Icons.Default.BeachAccess
            71, 73, 75, 77, 85, 86 -> Icons.Default.AcUnit
            95, 96, 99 -> Icons.Default.FlashOn
            else -> Icons.Default.WbSunny
        }
        Icon(
            imageVector = icon,
            contentDescription = getWeatherDescription(weatherCode),
            modifier = modifier.size(48.dp),
            tint = MaterialTheme.colors.primary
        )
    }

    @Composable
    fun TemperatureText(temperature: Double, modifier: Modifier = Modifier) {
        Text(
            text = "${temperature.toInt()}°C",
            style = MaterialTheme.typography.h3,
            color = MaterialTheme.colors.onSurface,
            modifier = modifier
        )
    }

    fun formatTime(isoTime: String): String {
        return try {
            isoTime.substring(11, 16)
        } catch (e: Exception) {
            isoTime
        }
    }
    
    fun getAlertLevel(weatherCode: Int): String {
        return when (weatherCode) {
            95, 96, 99 -> "橙色预警"
            65, 67, 82 -> "黄色预警"
            else -> ""
        }
    }
}
