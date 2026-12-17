package com.example.myapplication.model

import com.google.android.gms.maps.model.LatLng

data class City(
    val name: String,
    val weather: String? = null,
    val location: LatLng? = null,
    val isFavorite: Boolean = false
)
