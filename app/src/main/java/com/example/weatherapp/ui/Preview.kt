package com.example.weatherapp.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.weatherapp.data.model.City
import com.example.weatherapp.data.model.CurrentWeather
import com.example.weatherapp.data.model.Daily
import com.example.weatherapp.data.model.Hourly
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.ui.screen.MainScreen
import com.example.weatherapp.ui.viewmodel.WeatherViewModel

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    val context = LocalContext.current
    val mockWeatherResponse = WeatherResponse(
        current_weather = CurrentWeather(
            temperature = 25.5,
            windspeed = 10.2,
            winddirection = 180.0,
            weathercode = 0,
            time = "2023-05-20T12:00"
        ),
        hourly = Hourly(
            time = listOf("2023-05-20T00:00", "2023-05-20T01:00"),
            temperature_2m = listOf(20.0, 21.0),
            precipitation = listOf(0.0, 0.0),
            windspeed_10m = listOf(5.0, 6.0),
            relativehumidity_2m = listOf(60.0, 65.0),
            apparent_temperature = listOf(24.0, 25.0),
            precipitation_probability = listOf(0, 5)
        ),
        daily = Daily(
            time = listOf("2023-05-20", "2023-05-21", "2023-05-22"),
            weathercode = listOf(0, 1, 2),
            temperature_2m_max = listOf(25.0, 26.0, 27.0),
            temperature_2m_min = listOf(18.0, 19.0, 20.0),
            precipitation_probability_max = listOf(0, 10, 20)
        ),
        timezone = "Asia/Shanghai"
    )
    
    val mockWeatherRepository = object : com.example.weatherapp.data.repository.WeatherRepository(
        object : com.example.weatherapp.data.remote.WeatherApiService {
            override suspend fun getWeather(
                latitude: Double,
                longitude: Double,
                currentWeather: Boolean,
                hourly: String,
                daily: String,
                timezone: String
            ): WeatherResponse {
                return mockWeatherResponse
            }
        },
        context
    ) {
        override suspend fun getWeather(city: City): Result<WeatherResponse> {
            return Result.success(mockWeatherResponse)
        }
    }
    
    val mockCityRepository = object : com.example.weatherapp.data.repository.CityRepository() {
        override val cities = listOf(City("武汉", 30.59, 114.30))
    }
    
    val mockViewModel = WeatherViewModel(
        weatherRepository = mockWeatherRepository,
        cityRepository = mockCityRepository
    )
    
    MainScreen(viewModel = mockViewModel)
}
