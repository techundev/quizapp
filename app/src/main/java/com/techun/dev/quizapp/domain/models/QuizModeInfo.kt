package com.techun.dev.quizapp.domain.models

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class QuizModeInfo(
    val mode: QuizMode,
    val icon: ImageVector,
    val title: String,
    val description: String,
    val activeColor: Color,
    val backgroundColor: Color,
)
