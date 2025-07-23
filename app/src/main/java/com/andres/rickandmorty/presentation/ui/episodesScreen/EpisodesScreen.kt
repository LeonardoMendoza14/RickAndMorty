package com.andres.rickandmorty.presentation.ui.episodesScreen

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.graphics.Color
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.paging.compose.collectAsLazyPagingItems
import com.andres.rickandmorty.presentation.ui.episodesScreen.episodesContent.EpisodesContent
import com.andres.rickandmorty.presentation.ui.episodesScreen.episodesViewModel.EpisodesViewModel
import com.andres.rickandmorty.presentation.ui.theme.colorBG

@Composable
fun EpisodesScreen(
    navController: NavHostController,
    viewModel: EpisodesViewModel = hiltViewModel()
){
    val episodes = viewModel.episodes.collectAsLazyPagingItems()

    Scaffold(
        containerColor = colorBG,
        content = {paddingValues ->
            EpisodesContent(navController, episodes, paddingValues)
        }
    )
}