package com.example.weatherapp.data.repository

import com.example.weatherapp.data.model.City

open class CityRepository {
    open val cities = listOf(
        City("武汉", 30.59, 114.30),
        City("北京", 39.90, 116.40),
        City("上海", 31.23, 121.47),
        City("广州", 23.13, 113.26),
        City("深圳", 22.54, 114.05),
        City("杭州", 30.27, 120.15),
        City("成都", 30.57, 104.06),
        City("西安", 34.27, 108.93),
        City("重庆", 29.56, 106.55),
        City("南京", 32.06, 118.79)
    )

    fun searchCities(query: String): List<City> {
        if (query.isEmpty()) {
            return cities
        }
        return cities.filter { it.name.contains(query, ignoreCase = true) }
    }
}
