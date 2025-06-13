package com.andres.rickandmorty.presentation.homeScreen.HomeContent

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.andres.rickandmorty.presentation.homeScreen.nav.HomeNavController

@Composable
fun HomeContent(homeNavController: NavHostController, paddingValues: PaddingValues){
    Box(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
    ){
        HomeNavController(homeNavController = homeNavController)
    }
}