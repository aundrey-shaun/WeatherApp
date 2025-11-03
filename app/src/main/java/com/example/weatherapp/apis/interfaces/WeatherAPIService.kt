package com.example.weatherapp.apis.interfaces

import com.example.weatherapp.models.current.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherAPIService {
    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("lat") lat: String,
        @Query("lon") lon: String,
        @Query("apiid") apiid: String,
        @Query("units") units: String
    ): WeatherResponse
}