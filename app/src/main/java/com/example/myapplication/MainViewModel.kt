package com.example.myapplication

import android.app.Application
import android.content.Context
import androidx.compose.runtime.toMutableStateList
import androidx.lifecycle.AndroidViewModel
import com.example.myapplication.model.City
import com.google.android.gms.maps.model.LatLng
import org.json.JSONArray
import org.json.JSONObject

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val preferences = application.getSharedPreferences(
        "weather_app",
        Context.MODE_PRIVATE
    )

    private val _cities = loadCities().toMutableStateList()

    val cities
        get() = _cities.toList()

    private fun loadCities(): List<City> {
        val json = preferences.getString("cities", null)
            ?: return emptyList()

        return try {
            val array = JSONArray(json)

            List(array.length()) { i ->
                val item = array.getJSONObject(i)

                val location = if (
                    item.has("latitude") &&
                    !item.isNull("latitude") &&
                    item.has("longitude") &&
                    !item.isNull("longitude")
                ) {
                    LatLng(
                        item.getDouble("latitude"),
                        item.getDouble("longitude")
                    )
                } else {
                    null
                }

                City(
                    name = item.getString("name"),
                    weather = if (item.isNull("weather")) null
                    else item.optString("weather"),
                    location = location,
                    isFavorite = item.optBoolean("isFavorite", false)
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    private fun saveCities() {
        val array = JSONArray()

        _cities.forEach { city ->
            val item = JSONObject()

            item.put("name", city.name)
            item.put("weather", city.weather ?: JSONObject.NULL)
            item.put("isFavorite", city.isFavorite)
            item.put("latitude", city.location?.latitude ?: JSONObject.NULL)
            item.put("longitude", city.location?.longitude ?: JSONObject.NULL)

            array.put(item)
        }

        preferences.edit()
            .putString("cities", array.toString())
            .apply()
    }

    fun remove(city: City) {
        val index = _cities.indexOf(city)

        if (index != -1) {
            _cities[index] = city.copy(isFavorite = false)
            saveCities()
        }
    }

    fun add(name: String, location: LatLng? = null) {
        _cities.add(City(name = name, location = location))
        saveCities()
    }

    fun toggleFavorite(city: City) {
        val index = _cities.indexOf(city)

        if (index != -1) {
            _cities[index] = city.copy(
                isFavorite = !city.isFavorite
            )
            saveCities()
        }
    }
}
