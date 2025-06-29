package com.andres.rickandmorty.presentation.ui.episodesScreen.episodesContent

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.paging.compose.LazyPagingItems
import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel
import com.andres.rickandmorty.presentation.components.EpisodeCard
import com.andres.rickandmorty.presentation.ui.episodesScreen.episodesViewModel.EpisodesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EpisodesContent(navController: NavHostController, episodes: LazyPagingItems<RickMortyEpisodeModel>, paddingValues: PaddingValues, viewModel: EpisodesViewModel = hiltViewModel()){
    Column(
        Modifier
            .padding(horizontal = 16.dp)) {

        SearchBar(
            query = "Buscar",
            onQueryChange = {},
            onSearch = {},
            active = false,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = Color.Black
                )

            },
            onActiveChange = {},
            colors = SearchBarDefaults.colors(
                containerColor = Color.LightGray,

                ),
            shape = SearchBarDefaults.inputFieldShape,

            ) {

        }

        LazyColumn(Modifier.padding(vertical = 8.dp)){
            items(episodes.itemCount){index ->
                val episode = episodes[index]
                episode?.let {
                    EpisodeCard(
                        id = it.id,
                        name = it.name,
                        airDate = it.airDate,
                        characters = it.characters,
                        characterList = viewModel.charactersByEpisode[it.id],
                        episode = it.episode,
                        created = it.created,
                        onClick = { episodeId, characterUrls ->
                            viewModel.getCharacterList(episodeId, characterUrls)
                        }
                    )
                }

            }
        }
    }
}