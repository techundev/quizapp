package com.techun.dev.quizapp.view.quiz.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techun.dev.quizapp.view.core.components.QuizText

@Composable
fun QuizOptionButton(
    text: String, modifier: Modifier = Modifier, isSelected: Boolean = false, onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(56.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) MaterialTheme.colorScheme.secondary
            else MaterialTheme.colorScheme.surface,
            contentColor = if (isSelected) MaterialTheme.colorScheme.onSecondary
            else MaterialTheme.colorScheme.onSurface
        ),
        border = BorderStroke(
            width = 1.dp, color = if (isSelected) Color.Transparent
            else MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
        )
    ) {
        QuizText(text = text, style = MaterialTheme.typography.bodyMedium)
    }
}