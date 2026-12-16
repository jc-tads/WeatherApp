package com.example.myapplication.model

data class City(
    val name: String,
    val weather: String? = null,
    val location: String? = null,
    val isFavorite: Boolean = false
)
