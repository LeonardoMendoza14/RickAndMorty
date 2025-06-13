package com.andres.rickandmorty.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.andres.rickandmorty.presentation.ui.homeScreen.HomeScreen

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = AppScreen.Home.route
    ){
        composable(AppScreen.Home.route){ HomeScreen(navController) }
    }
}