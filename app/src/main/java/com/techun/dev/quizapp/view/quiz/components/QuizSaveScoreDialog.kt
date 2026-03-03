package com.techun.dev.quizapp.view.quiz.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.techun.dev.quizapp.view.core.components.QuizButton
import com.techun.dev.quizapp.view.core.components.QuizText
import com.techun.dev.quizapp.view.core.components.QuizTextField

@Composable
fun QuizSaveScoreDialog(
    totalScore: Int, playerName: String, onNameChange: (String) -> Unit, onConfirm: () -> Unit
) {
    Dialog(onDismissRequest = {}) { // No se puede cerrar sin guardar
        Card(
            shape = RoundedCornerShape(28.dp), colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier.padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Icono trofeo
                Icon(
                    imageVector = Icons.Default.EmojiEvents,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary, // AmberOrange
                    modifier = Modifier.size(48.dp)
                )

                QuizText(
                    text = "Quiz Finished!",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                // Punteo final
                QuizText(
                    text = "$totalScore pts",
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.primary // CyanNeon
                )

                QuizText(
                    text = "Enter your name to save your score",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )

                // Input nombre
                QuizTextField(
                    value = playerName,
                    onValueChange = onNameChange,
                    label = "Your name...",
                    singleLine = true,
                    shape = CircleShape,
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )

                // Botón confirmar
                QuizButton(
                    text = "Save & See Ranking",
                    enabled = playerName.isNotBlank(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    onclick = onConfirm,
                    shape = CircleShape
                )
            }
        }
    }
}