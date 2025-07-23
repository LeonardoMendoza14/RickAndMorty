package com.andres.rickandmorty.presentation.ui.characters_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.andres.rickandmorty.R
import com.andres.rickandmorty.presentation.ui.characters_screen.charactersViewModel.CharactersViewModel
import com.andres.rickandmorty.presentation.components.CharacterCard
import com.andres.rickandmorty.presentation.ui.characters_screen.nav.CharactersRoutes
import com.andres.rickandmorty.presentation.ui.theme.colorBG


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersScreen(
    homeNavController: NavHostController,
    charactersViewModel: CharactersViewModel = hiltViewModel()
) {
    val characters = charactersViewModel.characters.collectAsLazyPagingItems()
    val query = charactersViewModel.query.collectAsState().value

    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = colorBG
            )
            .padding(horizontal = 16.dp)

    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Top
        ) {
            Image(
                modifier = Modifier.width(200.dp),
                painter = painterResource(id = R.drawable.img_header),
                contentDescription = "header",
            )

        }

        SearchBar(
            query = query,
            onQueryChange = {
                charactersViewModel.setQuery(it)
            },
            onSearch = {
                keyboardController?.hide()
                focusManager.clearFocus()
            },
            active = false,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = Color.Black
                )

            },
            trailingIcon = {
                if(query.isNotEmpty()) {
                    Icon(
                        modifier = Modifier
                            .clickable {
                                charactersViewModel.setQuery("")
                                characters.refresh()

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

        LazyColumn(modifier = Modifier.padding(vertical = 8.dp)) {

            when (characters.loadState.refresh) {
                is LoadState.Loading -> {
                    items(6) {
                        CharacterCard(
                            id = 0,
                            name = "",
                            image = "",
                            status = "",
                            gender = "",
                            url = "",
                            isPlaceholder = true,
                            onClick = { }
                        )
                    }
                }

                is LoadState.Error -> {
                    item {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ){
                            Button(onClick = { characters.retry() }) {
                                Text("Reintentar")
                            }
                        }
                    }
                }

                else -> {
                    items(characters.itemCount) { index ->
                        val character = characters[index]
                        character?.let {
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
            }

            when (characters.loadState.append) {
                is LoadState.Loading -> {
                    item {
                        CircularProgressIndicator(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .wrapContentWidth(Alignment.CenterHorizontally)
                        )
                    }
                }

                is LoadState.Error -> {
                    item {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Button(onClick = { characters.retry() }) {
                                Text("Reintentar")
                            }
                        }
                    }
                }

                else -> {}
            }
        }

    }
}

@Preview(apiLevel = 35)
@Composable
fun PreviewCharactersScreen() {
    CharactersScreen(rememberNavController())
}