package com.techun.dev.quizapp.domain.models

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class MenuAction(
    val label: String, val icon: ImageVector, val accentColor: Color, val onClick: () -> Unit
)