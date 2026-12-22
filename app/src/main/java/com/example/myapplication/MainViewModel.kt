
package com.example.myapplication

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.myapplication.db.fb.FBCity
import com.example.myapplication.db.fb.FBDatabase
import com.example.myapplication.db.fb.FBUser
import com.example.myapplication.db.fb.toFBCity
import com.example.myapplication.model.City
import com.example.myapplication.model.User
import com.google.android.gms.maps.model.LatLng

class MainViewModel(
    private val db: FBDatabase
) : ViewModel(), FBDatabase.Listener {

    private val _user = mutableStateOf<User?>(null)

    val user: User?
        get() = _user.value

    private val _cities = mutableStateListOf<City>()

    val cities: List<City>
        get() = _cities.toList()

    init {
        db.setListener(this)
    }

    fun remove(city: City) {
        db.remove(city.toFBCity())
    }

    fun removeFavorite(city: City) {
        val index = _cities.indexOfFirst { it.name == city.name }

        if (index != -1) {
            _cities[index] = _cities[index].copy(isFavorite = false)
            db.add(_cities[index].toFBCity())
        }
    }

    fun add(name: String, location: LatLng? = null) {
        val city = City(name = name, location = location)
        db.add(city.toFBCity())
    }

    fun toggleFavorite(city: City) {
        val index = _cities.indexOfFirst { it.name == city.name }

        if (index != -1) {
            val updatedCity = _cities[index].copy(
                isFavorite = !_cities[index].isFavorite
            )

            db.add(updatedCity.toFBCity())
        }
    }

    override fun onUserLoaded(user: FBUser) {
        _user.value = user.toUser()
    }

    override fun onUserSignOut() {
        _user.value = null
        _cities.clear()
    }

    override fun onCityAdded(city: FBCity) {
        val convertedCity = city.toCity()

        if (_cities.none { it.name == convertedCity.name }) {
            _cities.add(convertedCity)
        }
    }

    override fun onCityUpdated(city: FBCity) {
        val convertedCity = city.toCity()
        val index = _cities.indexOfFirst { it.name == convertedCity.name }

        if (index != -1) {
            _cities[index] = convertedCity
        }
    }

    override fun onCityRemoved(city: FBCity) {
        _cities.removeAll { it.name == city.name }
    }
}
