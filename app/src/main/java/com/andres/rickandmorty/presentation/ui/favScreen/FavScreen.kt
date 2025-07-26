package com.andres.rickandmorty.presentation.ui.favScreen

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.andres.rickandmorty.presentation.components.CharacterCard
import com.andres.rickandmorty.presentation.components.EpisodeCard
import com.andres.rickandmorty.presentation.ui.characters_screen.nav.CharactersRoutes
import com.andres.rickandmorty.presentation.ui.favScreen.favScreenViewModel.FavScreenViewModel
import com.andres.rickandmorty.presentation.ui.favScreen.favScreenViewModel.QueryType
import com.andres.rickandmorty.presentation.ui.theme.colorGreenLive

@Composable
fun FavScreen(navController: NavHostController, viewModel: FavScreenViewModel = hiltViewModel()){
    val queryType by viewModel.query

    Scaffold(
        topBar = {
            FavScreenTopAppBar(queryType, onQueryChange = {viewModel.setQueryType(it)})
        },
        content = { paddingValues ->
            FavScreenContent(paddingValues = paddingValues, homeNavController = navController)
        },
        containerColor = Color.Black
    )
}

@Composable
fun FavScreenTopAppBar(
    queryType: QueryType,
    onQueryChange: (QueryType) -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .padding(vertical = 20.dp)
            .background(Color.Black),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(onClick = {
            onQueryChange(QueryType.CHARACTER)
        },
            modifier = Modifier.padding(start = 20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = if(queryType == QueryType.CHARACTER) colorGreenLive else Color.Transparent)
        ) {
            Text(
                text = "Characters",
                color = if(queryType == QueryType.CHARACTER) Color.White else Color.LightGray
            )
        }

        Button(onClick = {
            onQueryChange(QueryType.EPISODE)
        },
            modifier = Modifier.padding(start = 20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = if(queryType == QueryType.EPISODE) colorGreenLive else Color.Transparent)
        ) {
            Text(
                text = "Episodes",
                color = if(queryType == QueryType.EPISODE) Color.White else Color.LightGray
            )
        }
    }
}

@Composable
fun FavScreenContent(
    paddingValues: PaddingValues,
    viewModel: FavScreenViewModel = hiltViewModel(),
    homeNavController: NavHostController
) {

    val episodes = viewModel.episodes.collectAsState()

    Box(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
            .background(Color.Black)
    ){

        LazyColumn {
            when(viewModel.query.value){

                QueryType.CHARACTER -> {
                    items(viewModel.characters.value){
                        it.let {
                            CharacterCard(
                                id = it.id,
                                name = it.name,
                                image = it.image,
                                status = it.status,
                                gender = it.gender,
                                url = it.url,
                                onClick = {
                                    homeNavController.navigate(CharactersRoutes.CharacterDetail.createRoute(it.id)){

                                    }
                                }
                            )
                        }
                    }
                }

                QueryType.EPISODE -> {
                    items(episodes.value) {
                        Log.e("ITEM_EPISODE", "${it.name}")
                        it.let {
                            EpisodeCard(
                                id = it.id,
                                name = it.name,
                                airDate = it.airDate,
                                characters = it.characters,
                                characterList = viewModel.charactersByEpisode[it.id],
                                episode = it.episode,
                                created = it.created,
                                isFavourite = true,
                                onClickFav = {
                                    viewModel.deleteFavEpisode(it.id)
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
    }
}
