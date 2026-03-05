package com.techun.dev.quizapp.view.settings.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techun.dev.quizapp.view.core.components.QuizText
import com.techun.dev.quizapp.view.settings.Amber
import com.techun.dev.quizapp.view.settings.AmberDark

@Composable
fun QuestionChip(
    number: Int, isSelected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier
) {
    val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
    val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant

    val scale by animateFloatAsState(
        if (isSelected) 1.05f else 1f, spring(stiffness = Spring.StiffnessMedium), label = "scale"
    )

    Box(
        modifier
            .scale(scale)
            .clip(MaterialTheme.shapes.small)
            .background(
                if (isSelected) Brush.linearGradient(listOf(Amber, AmberDark))
                else Brush.linearGradient(listOf(surfaceVariant, surfaceVariant))
            )
            .clickable(remember { MutableInteractionSource() }, null, onClick = onClick)
            .padding(vertical = 10.dp), contentAlignment = Alignment.Center
    ) {
        QuizText(
            "$number",
            fontWeight = FontWeight.ExtraBold,
            fontSize = 15.sp,
            color = if (isSelected) Color.White else onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}
