package com.example.animation.demos

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun TransitionDemo() {
    var isToggled by remember { mutableStateOf(false) }

    val transition = updateTransition(
        targetState = isToggled,
        label = "toggle"
    )

    val color by transition.animateColor(
        label = "color"
    ) { state ->
        if (state) Color.Green else Color.Gray
    }

    val size by transition.animateDp(
        label = "size"
    ) { state ->
        if (state) 120.dp else 80.dp
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .background(color, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (isToggled) "ON" else "OFF",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }

        Button(
            onClick = { isToggled = !isToggled }
        ) {
            Text("Toggle")
        }
    }
}
