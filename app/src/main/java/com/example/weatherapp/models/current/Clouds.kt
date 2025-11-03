package com.example.weatherapp.models.current

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.SerialName

data class Clouds(
    @SerializedName("all")
    val all: Int
)

