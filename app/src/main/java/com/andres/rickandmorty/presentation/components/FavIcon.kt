package com.andres.rickandmorty.presentation.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@Composable
fun FavIcon(
    isFavorite: Boolean,
    onClick: () -> Unit,
    icon: ImageVector = Icons.Outlined.FavoriteBorder,
    iconFilled: ImageVector = Icons.Filled.Favorite,
    startColor: Color = Color.Gray,
    endColor: Color = Color.Red
) {
    // Animación de escala
    val scale by animateFloatAsState(
        targetValue = if (isFavorite) 1.2f else 1f,
        animationSpec = tween(durationMillis = 200)
    )

    // Color animado
    val tint by animateColorAsState(
        targetValue = if (isFavorite) endColor else startColor,
        animationSpec = tween(durationMillis = 300)
    )

    IconButton(
        onClick = onClick,
        modifier = Modifier
            .size(48.dp)
            .graphicsLayer(
                scaleX = scale,
                scaleY = scale)
    ) {
        Icon(
            imageVector = if (isFavorite) iconFilled else icon,
            contentDescription = if (isFavorite) "Quitar de favoritos" else "Agregar a favoritos",
            tint = tint,
            modifier = Modifier.size(32.dp)
        )
    }
}