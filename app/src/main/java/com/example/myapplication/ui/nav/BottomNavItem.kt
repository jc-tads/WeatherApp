package com.example.myapplication.ui.nav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val title: String,
    val icon: ImageVector,
    val route: Route
) {

    data object HomeButton : BottomNavItem(
        title = "Home",
        icon = Icons.Filled.Home,
        route = Route.Home
    )

    data object ListButton : BottomNavItem(
        title = "Favoritas",
        icon = Icons.Filled.Favorite,
        route = Route.List
    )

    data object MapButton : BottomNavItem(
        title = "Mapa",
        icon = Icons.Filled.LocationOn,
        route = Route.Map
    )
}