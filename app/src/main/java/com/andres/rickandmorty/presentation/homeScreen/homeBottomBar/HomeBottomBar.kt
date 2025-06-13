package com.andres.rickandmorty.presentation.homeScreen.homeBottomBar

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.andres.rickandmorty.presentation.homeScreen.nav.HomeNavBarRoutes

@Composable
fun HomeBottomBar(homeNavController: NavHostController){
    val currentScreen = homeNavController.currentBackStackEntryAsState().value?.destination?.route

    NavigationBar{
        listOf(HomeNavBarRoutes.Characters, HomeNavBarRoutes.Episodes, HomeNavBarRoutes.Favorites).forEach { screen ->
            NavigationBarItem(
                selected = screen.route == currentScreen,
                onClick = {
                    homeNavController.navigate(screen.route){
                        popUpTo(homeNavController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = {
                    Icon(imageVector = screen.icon, contentDescription = "")
                },
                label = { Text(text = screen.label) }
            )
        }
    }
}