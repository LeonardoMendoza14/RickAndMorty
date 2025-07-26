package com.andres.rickandmorty.presentation.ui.episodesScreen.episodesContent

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.paging.compose.LazyPagingItems
import com.andres.rickandmorty.domain.model.RickMortyEpisodeModel
import com.andres.rickandmorty.presentation.components.EpisodeCard
import com.andres.rickandmorty.presentation.ui.episodesScreen.episodesViewModel.EpisodesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EpisodesContent(
    navController: NavHostController,
    episodes: LazyPagingItems<RickMortyEpisodeModel>,
    paddingValues: PaddingValues,
    viewModel: EpisodesViewModel = hiltViewModel()){

    val query = viewModel.query.collectAsState().value

    val favoriteEpisodeIds = viewModel.favorites.collectAsState().value


    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    Column(
        Modifier
            .padding(horizontal = 16.dp)) {

        SearchBar(
            query = query,
            onQueryChange = {
                viewModel.onQueryChange(it)
            },
            onSearch = {
                keyboardController?.hide()
                focusManager.clearFocus()
            },
            active = false,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search by name",
                    tint = Color.Black
                )

            },
            trailingIcon = {
                if(query.isNotEmpty()) {
                    Icon(
                        modifier = Modifier
                            .clickable {
                                viewModel.onQueryChange("")
                                episodes.refresh()

                                keyboardController?.hide()
                                focusManager.clearFocus()
                            },
                        imageVector = Icons.Default.Close,
                        contentDescription = "Clear",
                        tint = Color.Black
                    )
                }
            },
            onActiveChange = {},
            colors = SearchBarDefaults.colors(
                containerColor = Color.LightGray,

                ),
            shape = SearchBarDefaults.inputFieldShape,
            placeholder = { Text(text = "Search by name", color = Color.Black) }
            ) {

        }

        LazyColumn(Modifier.padding(vertical = 8.dp)){
            items(episodes.itemCount){index ->
                val episode = episodes[index]
                episode?.let {
                    val isFav = favoriteEpisodeIds.contains(it.id)

                    EpisodeCard(
                        id = it.id,
                        name = it.name,
                        airDate = it.airDate,
                        characters = it.characters,
                        characterList = viewModel.charactersByEpisode[it.id],
                        episode = it.episode,
                        created = it.created,
                        isFavourite = isFav,
                        onClickFav = {
                            viewModel.onFavClick(id = it.id, episode = it)
                        },
                        onClick = { episodeId, characterUrls ->
                            viewModel.getCharacterList(episodeId, characterUrls)
                        }
                    )
                }

            }
        }
    }
}