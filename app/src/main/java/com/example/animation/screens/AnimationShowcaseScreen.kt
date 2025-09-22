package com.example.animation.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.animation.demos.AnimateAsStateDemo
import com.example.animation.demos.AnimateContentSizeDemo
import com.example.animation.demos.AnimatedContentDemo
import com.example.animation.demos.AnimatedVisibilityDemo
import com.example.animation.demos.InfiniteTransitionDemo
import com.example.animation.demos.TransitionDemo
import com.example.animation.ui.DemoSection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimationShowcaseScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Animation Showcase",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            DemoSection(title = "Animate Content Size") {
                AnimateContentSizeDemo()
            }

            DemoSection(title = "Animated Content") {
                AnimatedContentDemo()
            }

            DemoSection(title = "Animate As State") {
                AnimateAsStateDemo()
            }

            DemoSection(title = "Transition") {
                TransitionDemo()
            }

            DemoSection(title = "Animated Visibility") {
                AnimatedVisibilityDemo()
            }

            DemoSection(title = "Infinite Transition") {
                InfiniteTransitionDemo()
            }
        }
    }
}
