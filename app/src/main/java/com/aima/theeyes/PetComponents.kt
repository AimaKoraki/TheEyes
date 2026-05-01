package com.aima.theeyes

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun PetScreen(viewModel: PetViewModel) {
    val state by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(60.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Eye(state.targetGazeX, state.targetGazeY)
            Eye(state.targetGazeX, state.targetGazeY)
        }
    }
}

@Composable
fun Eye(gazeX: Float, gazeY: Float) {
    // Smoothly animate the pupil movement
    val animatedX by animateFloatAsState(targetValue = gazeX, animationSpec = tween(150))
    val animatedY by animateFloatAsState(targetValue = gazeY, animationSpec = tween(150))

    Canvas(modifier = Modifier.size(150.dp, 200.dp)) {
        val centerX = size.width / 2
        val centerY = size.height / 2

        // Draw Sclera (The white part)
        drawOval(
            color = Color.White,
            size = Size(size.width, size.height)
        )

        // Calculate Pupil Position (constrained within the eye)
        val pupilMaxOffsetW = size.width * 0.25f
        val pupilMaxOffsetH = size.height * 0.25f

        val offsetX = (animatedX - 0.5f) * pupilMaxOffsetW * 2
        val offsetY = (animatedY - 0.5f) * pupilMaxOffsetH * 2

        // Draw Pupil
        drawCircle(
            color = Color(0xFF1A1A1A),
            radius = 40.dp.toPx(),
            center = Offset(centerX + offsetX, centerY + offsetY)
        )
    }
}