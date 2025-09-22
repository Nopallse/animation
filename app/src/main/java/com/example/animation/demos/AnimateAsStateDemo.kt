package com.example.animation.demos

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AnimateAsStateDemo() {
    var isClicked by remember { mutableStateOf(false) }

    val animatedColor by animateColorAsState(
        targetValue = if (isClicked) Color.Red else Color.Blue,
        animationSpec = tween(durationMillis = 1000),
        label = "color"
    )

    Box(
        modifier = Modifier
            .size(100.dp)
            .background(animatedColor, CircleShape)
            .clickable { isClicked = !isClicked },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Klik!",
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}
