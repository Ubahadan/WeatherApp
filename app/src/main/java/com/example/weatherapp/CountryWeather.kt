package com.example.weatherapp

data class CountryWeather(
    val cityName: String,
    var temp: String = "--",
    var condition: String = "Loading...",
    var emoji: String = "⏳"
)