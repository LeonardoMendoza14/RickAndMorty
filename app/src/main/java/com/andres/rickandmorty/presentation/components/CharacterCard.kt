package com.andres.rickandmorty.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.andres.rickandmorty.presentation.ui.theme.Pink40
import com.andres.rickandmorty.presentation.ui.theme.PurpleGrey40
import com.andres.rickandmorty.presentation.ui.theme.colorGreenKiwi
import com.andres.rickandmorty.presentation.ui.theme.colorRedDead
import com.google.accompanist.placeholder.PlaceholderHighlight
import com.google.accompanist.placeholder.material3.shimmer
import com.google.accompanist.placeholder.placeholder

@Composable
fun CharacterCard(
    id: Int,
    name: String,
    status: String,
    gender: String,
    image: String,
    url: String,
    isPlaceholder: Boolean = false
) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Row(
            modifier = Modifier
                .background(Color(0xFF2D2F3A))
                .padding(12.dp)
        ) {
            Image(
                painter = rememberAsyncImagePainter(image),
                contentDescription = "$name image",
                modifier = Modifier
                    .size(90.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .placeholder(
                        visible = isPlaceholder,
                        highlight = PlaceholderHighlight.shimmer(),
                        color = Color.Gray,
                        shape = RoundedCornerShape(5.dp)
                    ),
                contentScale = ContentScale.Crop

            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    text = "$name - id: $id",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = Color.White,
                    modifier = Modifier
                        .placeholder(
                            visible = isPlaceholder,
                            highlight = PlaceholderHighlight.shimmer(),
                            color = Color.Gray,
                            shape = RoundedCornerShape(5.dp)
                        )
                )

                Text(
                    text = status,
                    fontSize = 14.sp,
                    color = if(status == "Alive") colorGreenKiwi else if (status == "unknown") Pink40 else colorRedDead,
                    modifier = Modifier
                        .padding(bottom = 8.dp)
                        .placeholder(
                            visible = isPlaceholder,
                            highlight = PlaceholderHighlight.shimmer(),
                            color = Color.Gray,
                            shape = RoundedCornerShape(5.dp)
                        )
                )

                Text(
                    text = "Gender",
                    fontSize = 14.sp,
                    color = PurpleGrey40,
                    modifier = Modifier
                        .placeholder(
                            visible = isPlaceholder,
                            highlight = PlaceholderHighlight.shimmer(),
                            color = Color.Gray,
                            shape = RoundedCornerShape(5.dp)
                        )
                )

                Text(
                    text = gender,
                    fontSize = 14.sp,
                    color = Color.White,
                    modifier = Modifier
                        .padding(bottom = 8.dp)
                        .placeholder(
                            visible = isPlaceholder,
                            highlight = PlaceholderHighlight.shimmer(),
                            color = Color.Gray,
                            shape = RoundedCornerShape(10.dp)
                        )
                )
            }
        }
    }
}
