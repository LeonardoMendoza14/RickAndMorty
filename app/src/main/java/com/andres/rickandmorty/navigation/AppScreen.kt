package com.andres.rickandmorty.navigation

sealed class AppScreen(val route: String) {
    object Home: AppScreen("home")
}