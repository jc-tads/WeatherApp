package com.example.myapplication.ui.nav

import kotlinx.serialization.Serializable

@Serializable
sealed interface Route {

    @Serializable
    data object Home : Route

    @Serializable
    data object List : Route

    @Serializable
    data object Map : Route
}