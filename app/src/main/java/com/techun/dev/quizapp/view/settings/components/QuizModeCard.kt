package com.techun.dev.quizapp.view.settings.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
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
import com.techun.dev.quizapp.domain.models.QuizModeInfo
import com.techun.dev.quizapp.view.core.components.QuizText
import com.techun.dev.quizapp.view.settings.BorderGray

@Composable
fun QuizModeCard(
    info: QuizModeInfo, isSelected: Boolean, onClick: () -> Unit
) {
    val surfaceColor = MaterialTheme.colorScheme.surface
    val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
    val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant
    val outlineColor = MaterialTheme.colorScheme.outline

    val bgColor by animateColorAsState(
        if (isSelected) surfaceColor else surfaceVariant, tween(250), label = "bg"
    )
    val borderColor by animateColorAsState(
        if (isSelected) info.activeColor else Color.Transparent, tween(250), label = "bd"
    )
    val iconBg by animateColorAsState(
        if (isSelected) info.activeColor else outlineColor,  // ✅ se adapta al tema
        tween(250), label = "ib"
    )
    val textColor by animateColorAsState(
        if (isSelected) info.activeColor else onSurfaceVariant, // ✅ legible en claro y oscuro
        tween(250), label = "tc"
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .background(bgColor)
            .border(2.dp, borderColor, MaterialTheme.shapes.medium)
            .clickable(
                remember { MutableInteractionSource() }, indication = null, onClick = onClick
            )
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Ícono
        Box(
            Modifier
                .size(42.dp)
                .clip(MaterialTheme.shapes.small)
                .background(iconBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                info.icon, null, tint = Color.White, modifier = Modifier.size(22.dp)
            )
        }

        // Textos
        Column(Modifier.weight(1f)) {
            QuizText(
                info.title, fontWeight = FontWeight.ExtraBold, fontSize = 14.sp, color = textColor
            )
            QuizText(
                info.description,
                fontSize = 11.sp,
                color = Color(0xFF999999),
                fontWeight = FontWeight.Medium
            )
        }

        // Radio custom
        Box(
            Modifier
                .size(20.dp)
                .clip(CircleShape)
                .border(2.5.dp, if (isSelected) info.activeColor else BorderGray, CircleShape)
                .background(if (isSelected) info.activeColor else Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            if (isSelected) Box(
                Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(Color.White)
            )
        }
    }
}