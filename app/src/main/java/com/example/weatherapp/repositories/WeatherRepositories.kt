package com.example.weatherapp.repositories

import com.example.weatherapp.apis.factory.RetrofitFactory
import com.example.weatherapp.models.current.WeatherResponse

class WeatherRepositories {

    private val weatherService = RetrofitFactory.createWeatherAPIService("")
    suspend fun getCurrentWeather(lat: String, lon: String): WeatherResponse {
        return weatherService.getCurrentWeather(lat, lon, "", "metric")
    }
}