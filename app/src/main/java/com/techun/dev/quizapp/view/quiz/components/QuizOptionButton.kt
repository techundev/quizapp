package com.techun.dev.quizapp.view.quiz.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.techun.dev.quizapp.domain.models.OptionState
import com.techun.dev.quizapp.view.core.components.QuizText

@Composable
fun QuizOptionButton(
    text: String,
    optionState: OptionState = OptionState.Neutral,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val backgroundColor by animateColorAsState(
        targetValue = when (optionState) {
            OptionState.Correct -> Color(0xFF4CAF50)
            OptionState.Incorrect -> Color(0xFFF44336)
            OptionState.Disabled -> MaterialTheme.colorScheme.surface.copy(alpha = 0.4f)
            OptionState.Neutral -> MaterialTheme.colorScheme.surface
        },
        label = "optionBackground"
    )

    val contentColor by animateColorAsState(
        targetValue = when (optionState) {
            OptionState.Correct, OptionState.Incorrect -> Color.White
            else -> MaterialTheme.colorScheme.onSurface
        },
        label = "optionContent"
    )

    val isEnabled = optionState == OptionState.Neutral

    Button(
        onClick = onClick,
        modifier = modifier.height(56.dp),
        shape = CircleShape,
        enabled = isEnabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = contentColor,
            disabledContainerColor = backgroundColor,
            disabledContentColor = contentColor
        ),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
        )
    ) {
        QuizText(text = text, style = MaterialTheme.typography.bodyMedium)
    }
}