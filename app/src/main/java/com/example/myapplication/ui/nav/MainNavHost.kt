package com.example.myapplication.ui.nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.MainViewModel
import com.example.myapplication.ui.HomePage
import com.example.myapplication.ui.ListPage
import com.example.myapplication.ui.MapPage

@Composable
fun MainNavHost(
    navController: NavHostController,
    viewModel: MainViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Route.Home,
        modifier = modifier
    ) {
        composable<Route.Home> {
            HomePage(viewModel = viewModel)
        }

        composable<Route.List> {
            ListPage(viewModel = viewModel)
        }

        composable<Route.Map> {
            MapPage(viewModel = viewModel)
        }
    }
}