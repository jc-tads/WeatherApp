package com.example.myapplication

import androidx.compose.runtime.toMutableStateList
import androidx.lifecycle.ViewModel
import com.example.myapplication.model.City

private fun getCities() = List(20) { i ->
    City(
        name = "Cidade $i",
        weather = "Carregando clima..."
    )
}

class MainViewModel : ViewModel() {

    private val _cities = getCities().toMutableStateList()

    val cities
        get() = _cities.toList()

    fun remove(city: City) {
        val index = _cities.indexOf(city)

        if (index != -1) {
            _cities[index] = city.copy(isFavorite = false)
        }
    }

    fun add(name: String) {
        _cities.add(City(name = name))
    }

    fun toggleFavorite(city: City) {
        val index = _cities.indexOf(city)

        if (index != -1) {
            _cities[index] = city.copy(
                isFavorite = !city.isFavorite
            )
        }
    }
}