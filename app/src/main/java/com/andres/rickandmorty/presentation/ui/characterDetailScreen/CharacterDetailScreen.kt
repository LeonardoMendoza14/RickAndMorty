package com.andres.rickandmorty.presentation.ui.characterDetailScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.sharp.Star
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import com.andres.rickandmorty.R
import com.andres.rickandmorty.presentation.components.DefaultTextColor
import com.andres.rickandmorty.presentation.components.DefaultTextData
import com.andres.rickandmorty.presentation.components.DefaultTextHeader
import com.andres.rickandmorty.presentation.components.FavIcon
import com.andres.rickandmorty.presentation.ui.characterDetailScreen.characterDetailViewModel.CharacterDetailViewModel
import com.andres.rickandmorty.presentation.ui.theme.PurpleGrey40
import com.andres.rickandmorty.presentation.ui.theme.colorBG
import com.andres.rickandmorty.presentation.ui.theme.colorGreenCalla
import com.andres.rickandmorty.presentation.ui.theme.colorGreenKiwi
import com.andres.rickandmorty.presentation.ui.theme.colorRedDead
import com.google.accompanist.placeholder.PlaceholderHighlight
import com.google.accompanist.placeholder.material3.shimmer
import com.google.accompanist.placeholder.placeholder

@Composable
fun CharacterDetailScreen(
    homeNavController: NavHostController,
    characterId: Int,
    viewModel: CharacterDetailViewModel = hiltViewModel()
) {

    LaunchedEffect(Unit) {
        viewModel.getCharacterDetails(characterId)
    }
    val character = viewModel.characterDetail.value
    val episodes = viewModel.episodes.value

    val isPlaceholder: Boolean = if(character != null) false else true
    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        ConstraintLayout(
            modifier = Modifier.fillMaxSize()
        ) {
            val (image, detail, header) = createRefs()
            val middleGuideline = createGuidelineFromBottom(0.5f)
            val afterMiddleGuideline = createGuidelineFromTop(0.6f)

            Image(
                modifier = Modifier
                    .fillMaxSize()
                    .constrainAs(image) {
                        top.linkTo(parent.top)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        bottom.linkTo(afterMiddleGuideline)
                        width = Dimension.fillToConstraints
                        height = Dimension.fillToConstraints
                    }.placeholder(
                        visible = isPlaceholder,
                        highlight = PlaceholderHighlight.shimmer(),
                        color = Color.Gray,
                        shape = RoundedCornerShape(5.dp)
                    ),
                contentScale = ContentScale.Crop,
                painter = rememberAsyncImagePainter(
                    model = character?.image,
                    error = painterResource(R.drawable.img_header)
                ),
                contentDescription = ""
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .background(
                        color = colorBG.copy(alpha = 0.5f)
                    )
                    .padding(horizontal = 8.dp)
                    .constrainAs(header) {
                        top.linkTo(parent.top)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        homeNavController.popBackStack()
                    }
                ) {
                    Icon(
                        modifier = Modifier.size(38.dp),
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "",
                        tint = Color.White
                    )
                }

                FavIcon(
                    isFavorite = viewModel.isFavourite.value,
                    onClick = {
                        viewModel.toggleFavourite()
                    }
                )

            }

            Column (
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        color = Color.Black,
                        shape = RoundedCornerShape(
                            topStart = 20.dp,
                            topEnd = 20.dp
                        )
                    )
                    .padding(16.dp)
                    .constrainAs(detail) {
                        top.linkTo(middleGuideline)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                        bottom.linkTo(parent.bottom)
                        width = Dimension.fillToConstraints
                        height = Dimension.fillToConstraints
                    },

                ) {

                if(character != null){

                    DefaultTextHeader(
                        text = "${character.name} - id: ${character.id}",
                        isPlaceholder = isPlaceholder
                    )

                    Spacer(Modifier.height(8.dp))

                    Row {
                        DefaultTextColor(
                            text = character.status,
                            textColor = Color.Black,
                            textBackground = when (character.status){
                                "Alive" -> colorGreenKiwi
                                "Dead" -> colorRedDead
                                else -> colorGreenCalla
                            },
                            isPlaceholder = isPlaceholder
                        )

                        Spacer(Modifier.width(8.dp))

                        DefaultTextColor(
                            text = character.species,
                            textColor = when (character.species) {
                                "Human" -> Color(0xFF2E7D32)
                                "Alien" -> Color(0xFF4A148C)
                                "Mythological Creature" -> Color(0xFFE65100)
                                "Humanoid" -> Color(0xFF01579B)
                                "Animal" -> Color(0xFFB71C1C)
                                else -> Color(0xFF616161)
                            },
                            textBackground = when (character.species) {
                                "Human" -> Color(0xFFD0F0C0)
                                "Alien" -> Color(0xFFD1C4E9)
                                "Mythological Creature" -> Color(0xFFFFE0B2)
                                "Humanoid" -> Color(0xFFB3E5FC)
                                "Animal" -> Color(0xFFFFCDD2)
                                else -> Color(0xFFE0E0E0)
                            },
                            isPlaceholder = isPlaceholder
                        )

                    }

                    Spacer(Modifier.height(16.dp))
                    HorizontalDivider()
                    Spacer(Modifier.height(8.dp))
                    LazyColumn {
                        item {

                            DefaultTextData(
                                label = "Gender",
                                data = character.gender,
                                isPlaceholder = isPlaceholder
                            )
                            DefaultTextData(
                                label = "Origin",
                                data = character.origin.name,
                                isPlaceholder = isPlaceholder
                            )
                            DefaultTextData(
                                label = "Location",
                                data = character.location.name,
                                isPlaceholder = isPlaceholder
                            )

                            Spacer(Modifier.height(4.dp))
                            HorizontalDivider()
                            Spacer(Modifier.height(4.dp))

                            DefaultTextColor(
                                text = "Episodes",
                                textColor = PurpleGrey40
                            )

                            Spacer(Modifier.height(4.dp))
                        }

                        items(episodes){ episode ->
                            Text(
                                text = " - ${episode.name}",
                                color = Color.White
                            )
                        }
                    }

                }

            }
        }
    }
}

@Preview
@Composable
fun PreviewCharacterDetailScreen() {
    CharacterDetailScreen(rememberNavController(), 1)
}