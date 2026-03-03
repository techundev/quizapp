package com.techun.dev.quizapp.view.settings.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.techun.dev.quizapp.domain.models.AppLanguage
import com.techun.dev.quizapp.view.core.components.QuizText
import com.techun.dev.quizapp.view.settings.Emerald

@Composable
fun LanguageCard(
    language: AppLanguage, isSelected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier
) {
    val surfaceColor = MaterialTheme.colorScheme.surface
    val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
    val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant
    val tertiary = MaterialTheme.colorScheme.tertiary

    val borderColor by animateColorAsState(
        if (isSelected) Emerald else Color.Transparent, tween(250), label = "b"
    )
    val bgColor by animateColorAsState(
        if (isSelected) surfaceColor else surfaceVariant, // ✅
        tween(250), label = "bg"
    )
    val textColor by animateColorAsState(
        if (isSelected) tertiary else onSurfaceVariant, // ✅
        tween(250), label = "t"
    )

    Row(
        modifier
            .clip(MaterialTheme.shapes.small)
            .background(bgColor)
            .border(2.5.dp, borderColor, MaterialTheme.shapes.small)
            .clickable(remember { MutableInteractionSource() }, null, onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Bandera como texto (emoji o abreviatura)
        QuizText(if (language == AppLanguage.SPANISH) "🇪🇸" else "🇺🇸", fontSize = 24.sp)
        QuizText(
            language.displayName, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = textColor
        )
    }
}