package com.andres.rickandmorty.presentation.ui.homeScreen.nav

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.andres.rickandmorty.presentation.ui.characterDetailScreen.CharacterDetailScreen
import com.andres.rickandmorty.presentation.ui.characters_screen.CharactersScreen
import com.andres.rickandmorty.presentation.ui.characters_screen.nav.CharactersRoutes
import com.andres.rickandmorty.presentation.ui.episodesScreen.EpisodesScreen
import com.andres.rickandmorty.presentation.ui.favScreen.FavScreen

@Composable
fun HomeNavController(homeNavController: NavHostController){
    NavHost(
        navController = homeNavController,
        startDestination = HomeNavBarRoutes.Characters.route
    ){
        composable(HomeNavBarRoutes.Characters.route){
            CharactersScreen(homeNavController)
        }

        composable(
            route = CharactersRoutes.CharacterDetail.route,
            arguments = listOf(navArgument("id") {type = NavType.IntType}
            )){backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 1
            CharacterDetailScreen(homeNavController, id)
        }

        composable(HomeNavBarRoutes.Episodes.route){
            EpisodesScreen(homeNavController)
        }
        composable(HomeNavBarRoutes.Favorites.route){
            FavScreen(homeNavController)
        }
    }
}