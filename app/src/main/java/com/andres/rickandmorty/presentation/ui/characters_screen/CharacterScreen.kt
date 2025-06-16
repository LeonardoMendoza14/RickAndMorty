package com.andres.rickandmorty.presentation.ui.characters_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.andres.rickandmorty.R
import com.andres.rickandmorty.presentation.ui.characters_screen.charactersViewModel.CharactersViewModel
import com.andres.rickandmorty.presentation.ui.component.CharacterCard
import com.andres.rickandmorty.presentation.ui.theme.colorBG

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharactersScreen(charactersViewModel: CharactersViewModel = hiltViewModel()) {
    val characters = charactersViewModel.characters.collectAsLazyPagingItems()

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
            query = "Buscar",
            onQueryChange = {},
            onSearch = {},
            active = false,
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search, contentDescription = "Search", tint = Color.Black
                )

            },
            onActiveChange = {},
            colors = SearchBarDefaults.colors(
                containerColor = Color.LightGray,

            ),
            shape = SearchBarDefaults.inputFieldShape,

        ){

        }

        LazyColumn(modifier = Modifier.padding(vertical = 8.dp)) {
            items(characters.itemCount){
                characters[it]?.let { characterModel ->
                    CharacterCard(
                        id = characterModel.id,
                        name = characterModel.name,
                        status = characterModel.status,
                        gender = characterModel.gender,
                        image = characterModel.image,
                        url = characterModel.url
                    )
                }
            }
        }

    }
}

@Composable
@Preview(apiLevel = 35)
fun PreviewCharactersScreen() {
    CharactersScreen()
}