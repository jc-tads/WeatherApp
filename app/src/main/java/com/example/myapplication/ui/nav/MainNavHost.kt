package com.example.myapplication.ui.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.ui.HomePage
import com.example.myapplication.ui.ListPage
import com.example.myapplication.ui.MapPage

@Composable
fun MainNavHost(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Route.Home
    ) {

        composable<Route.Home> {
            HomePage()
        }

        composable<Route.List> {
            ListPage()
        }

        composable<Route.Map> {
            MapPage()
        }
    }
}