package com.andres.rickandmorty.presentation.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.andres.rickandmorty.data.rickMortyApiService.character.rickMortyCharacterResponse.RickMortyLocationResponse
import com.andres.rickandmorty.domain.model.RickMortyCharacterModel
import com.andres.rickandmorty.presentation.ui.theme.colorGreenEndo

@Composable
fun EpisodeCard(
    id: Int,
    name: String,
    airDate: String,
    characters: List<String>,
    characterList: List<RickMortyCharacterModel>? = null,
    episode: String,
    created: String,
    isPlaceholder: Boolean = false,
    isFavourite: Boolean = false,
    onClickFav: () -> Unit = {},
    onClick: (Int, List<String>) -> Unit
) {

    var isExpanded by remember { mutableStateOf(false) }

    Column {
        Card(
            modifier = Modifier
                .padding(horizontal = 8.dp)
                .padding(top = 8.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(
                topStart = 12.dp,
                topEnd = 12.dp
            ),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Row(
                modifier = Modifier
                    .background(Color(0xFF2D2F3A))
                    .padding(12.dp)
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            DefaultTextHeader(
                                text = "$name - id: $id",
                                isPlaceholder = isPlaceholder
                            )

                            DefaultTextColor(
                                text = airDate,
                                textColor = colorGreenEndo,
                                isPlaceholder = isPlaceholder
                            )
                        }

                        FavIcon(
                            isFavorite = isFavourite,
                            onClick = { onClickFav() }
                        )

                    }

                    DefaultTextData(
                        label = "Episode",
                        data = episode,
                        isPlaceholder = isPlaceholder
                    )

                    DefaultTextData(
                        label = "Created",
                        data = created,
                        isPlaceholder = isPlaceholder
                    )

                }
            }
        }
        Spacer(Modifier.height(1.dp))
        Card (
            modifier = Modifier
                .padding(horizontal = 8.dp)
                .fillMaxWidth()
                .clickable {
                    isExpanded = !isExpanded
                    if (isExpanded && characterList == null) {
                        onClick(id, characters)
                    }
                },
            elevation = CardDefaults.cardElevation(8.dp),
            shape = RoundedCornerShape(
                bottomStart = 12.dp,
                bottomEnd = 12.dp

            )
        ){
            Column(Modifier.background(color = Color(0xFF2D2F3A))){

                AnimatedVisibility(visible = isExpanded) {
                    LazyColumn(Modifier
                        .heightIn(max = 300.dp)
                        .background(color = Color(0xFF2D2F3A))
                        .padding(16.dp)) {

                        if(characterList != null){

                            items(characterList) { character ->
                                CharacterCard(
                                    id = character.id,
                                    name = character.name,
                                    image = character.image,
                                    status = character.status,
                                    gender = character.gender,
                                    url = character.url,
                                    onClick = {}
                                )
                            }
                        }else{
                            items(1) {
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
                    }
                }

                Row(
                    modifier = Modifier
                        .background(color = Color(0xFF2D2F3A))
                        .padding(12.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = if (!isExpanded) "Ver personajes" else "Ocultar personajes",
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = if (!isExpanded) Icons.Default.KeyboardArrowDown else Icons.Default.KeyboardArrowUp,
                        contentDescription = "",
                        tint = Color.White
                    )
                }
            }
        }
    }
}


