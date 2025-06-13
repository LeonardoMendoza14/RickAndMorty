package com.andres.rickandmorty.presentation.ui.homeScreen.home_bottom_bar

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.andres.rickandmorty.presentation.ui.homeScreen.nav.HomeNavBarRoutes
import com.andres.rickandmorty.presentation.ui.theme.colorGreenKiwi
import com.andres.rickandmorty.presentation.ui.theme.colorPrimary
import com.andres.rickandmorty.presentation.ui.theme.colorSecondary

@Composable
fun HomeBottomBar(homeNavController: NavHostController){
    val currentScreen = homeNavController.currentBackStackEntryAsState().value?.destination?.route

    NavigationBar(
        containerColor = colorPrimary,
    ){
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
                    Icon(imageVector = screen.icon, contentDescription = "",  tint = Color.White)
                },
                label = { Text(text = screen.label, color = colorSecondary) },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = colorGreenKiwi.copy(alpha = 0.5f)
                )

            )
        }
    }
}


@Composable
@Preview
fun PreviewHomeBottomBar(){
    Column {
        HomeBottomBar(homeNavController = rememberNavController())
    }
}