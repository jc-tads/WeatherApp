package com.example.myapplication.db.fb

import com.example.myapplication.model.City
import com.google.android.gms.maps.model.LatLng

class FBCity {
    var name: String? = null
    var lat: Double? = null
    var lng: Double? = null
    var isFavorite: Boolean = false
    var weather: String? = null

    fun toCity(): City {
        val latlng = if (lat != null && lng != null) {
            LatLng(lat!!, lng!!)
        } else {
            null
        }

        return City(
            name = name!!,
            weather = weather,
            location = latlng,
            isFavorite = isFavorite
        )
    }
}

fun City.toFBCity(): FBCity {
    val fbCity = FBCity()
    fbCity.name = this.name
    fbCity.lat = this.location?.latitude ?: 0.0
    fbCity.lng = this.location?.longitude ?: 0.0
    fbCity.isFavorite = this.isFavorite
    fbCity.weather = this.weather

    return fbCity
}