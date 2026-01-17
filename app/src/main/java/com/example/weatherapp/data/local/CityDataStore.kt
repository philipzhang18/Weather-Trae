package com.example.weatherapp.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.weatherapp.data.model.City
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.dataStore by preferencesDataStore(name = "settings")

class CityDataStore(private val context: Context) {
    private val LAST_CITY_KEY = stringPreferencesKey("last_city")

    val lastCity: Flow<City?> = context.dataStore.data.map { preferences ->
        preferences[LAST_CITY_KEY]?.let { json ->
            try {
                Json.decodeFromString<City>(json)
            } catch (e: Exception) {
                null
            }
        }
    }

    suspend fun saveLastCity(city: City) {
        context.dataStore.edit { preferences ->
            preferences[LAST_CITY_KEY] = Json.encodeToString(city)
        }
    }
}
