package com.example.weatherapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.model.City
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.data.repository.CityRepository
import com.example.weatherapp.data.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val weatherRepository: WeatherRepository,
    private val cityRepository: CityRepository
) : ViewModel() {
    private val _weatherState = MutableStateFlow<WeatherState>(WeatherState.Loading)
    val weatherState: StateFlow<WeatherState> = _weatherState.asStateFlow()

    private val _selectedCity = MutableStateFlow(cityRepository.cities.first())
    val selectedCity: StateFlow<City> = _selectedCity.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<City>>(cityRepository.cities)
    val searchResults: StateFlow<List<City>> = _searchResults.asStateFlow()

    init {
        loadWeather()
    }

    fun loadWeather() {
        viewModelScope.launch {
            if (!_isRefreshing.value) {
                _weatherState.value = WeatherState.Loading
            }
            val result = weatherRepository.getWeather(_selectedCity.value)
            _weatherState.value = result.fold(
                onSuccess = { WeatherState.Success(it) },
                onFailure = { WeatherState.Error(it.message ?: "加载失败") }
            )
            _isRefreshing.value = false
        }
    }

    fun refresh() {
        _isRefreshing.value = true
        loadWeather()
    }

    fun selectCity(city: City) {
        _selectedCity.value = city
        loadWeather()
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        _searchResults.value = cityRepository.searchCities(query)
    }
}

sealed interface WeatherState {
    object Loading : WeatherState
    data class Success(val weatherResponse: WeatherResponse) : WeatherState
    data class Error(val message: String) : WeatherState
}
