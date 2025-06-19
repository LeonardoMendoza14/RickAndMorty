package com.andres.rickandmorty.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.andres.rickandmorty.presentation.ui.theme.Pink40
import com.andres.rickandmorty.presentation.ui.theme.PurpleGrey40
import com.andres.rickandmorty.presentation.ui.theme.colorGreenKiwi
import com.andres.rickandmorty.presentation.ui.theme.colorRedDead
import com.google.accompanist.placeholder.PlaceholderHighlight
import com.google.accompanist.placeholder.material3.shimmer
import com.google.accompanist.placeholder.placeholder


@Composable
fun DefaultTextData(
    label: String,
    labelTextSize: TextUnit = 14.sp,
    labelTextColor: Color = PurpleGrey40,
    labelTextBackground: Color = Color.Transparent,
    labelTextBackgroundCorner: Dp = 10.dp,
    data: String,
    dataTextSize: TextUnit = 14.sp,
    dataTextColor: Color = Color.White,
    dataTextBackground: Color = Color.Transparent,
    dataTextBackgroundCorner: Dp = 10.dp,
    isPlaceholder: Boolean = false
){
    Column {
        Text(
            text = label,
            fontSize = labelTextSize,
            color = labelTextColor,
            modifier = Modifier
                .placeholder(
                    visible = isPlaceholder,
                    highlight = PlaceholderHighlight.shimmer(),
                    color = Color.Gray,
                    shape = RoundedCornerShape(5.dp)
                )
                .background(
                    color = labelTextBackground,
                    shape = RoundedCornerShape(labelTextBackgroundCorner)
                )
        )

        Text(
            text = data,
            fontSize = dataTextSize,
            color = dataTextColor,
            modifier = Modifier
                .padding(bottom = 8.dp)
                .placeholder(
                    visible = isPlaceholder,
                    highlight = PlaceholderHighlight.shimmer(),
                    color = Color.Gray,
                    shape = RoundedCornerShape(10.dp)
                )

                .background(
                    color = dataTextBackground,
                    shape = RoundedCornerShape(dataTextBackgroundCorner)
                )
        )
    }
}

@Preview
@Composable
fun PreviewDefaultTextData(){
    DefaultTextData(
        label = "Label",
        data = "Data"
    )
}

@Composable
fun DefaultTextHeader(
    text: String,
    textSize: TextUnit = 20.sp,
    textColor: Color = Color.White,
    textBackground: Color = Color.Transparent,
    textBackgroundCorner: Dp = 10.dp,
    isPlaceholder: Boolean = false
){
    Text(
        text = text,
        fontWeight = FontWeight.Bold,
        fontSize = textSize,
        color = textColor,
        modifier = Modifier
            .placeholder(
                visible = isPlaceholder,
                highlight = PlaceholderHighlight.shimmer(),
                color = Color.Gray,
                shape = RoundedCornerShape(5.dp)
            )
            .background(color = textBackground, shape = RoundedCornerShape(textBackgroundCorner))
    )
}

@Preview
@Composable
fun PreviewDefaultTextHeader(){
    DefaultTextHeader(
        text = "Rick Sanchez - id: 1",

    )
}

@Composable
fun DefaultTextColor(
    text: String,
    textColor: Color,
    textSize: TextUnit = 14.sp,
    textBackground: Color = Color.Transparent,
    textBackgroundCorner: Dp = 10.dp,
    isPlaceHolder: Boolean = false
) {
    Text(
        text = text,
        fontWeight = FontWeight.Bold,
        fontSize = textSize,
        color = textColor,
        modifier = Modifier
            .placeholder(
                visible = isPlaceHolder,
                highlight = PlaceholderHighlight.shimmer(),
                color = Color.Gray,
                shape = RoundedCornerShape(5.dp)
            )
            .background(color = textBackground, shape = RoundedCornerShape(textBackgroundCorner))
    )
}