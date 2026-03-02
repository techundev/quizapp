package com.techun.dev.quizapp.view.quiz

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import com.techun.dev.quizapp.view.core.components.QuizAsyncImage
import com.techun.dev.quizapp.view.core.components.QuizButton
import com.techun.dev.quizapp.view.core.components.QuizText
import com.techun.dev.quizapp.view.quiz.components.QuizOptionsGrid
import com.techun.dev.quizapp.view.quiz.components.QuizProgressBar
import com.techun.dev.quizapp.view.quiz.components.QuizQuestionTopAppBar

@Composable
fun QuizScreen(
    viewModel: QuizViewModel = viewModel(), onNavigateToRanking: () -> Unit, onBackClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    val currentQuestion = uiState.questions[uiState.currentIndex]
    var playerName by remember { mutableStateOf("") }

    //Show dialog
    if (uiState.isQuizFinished) {
        SaveScoreDialog(
            totalScore = viewModel.totalScore,
            playerName = playerName,
            onNameChange = { playerName = it },
            onConfirm = {
                if (playerName.isNotBlank()) {
                    viewModel.saveScore(playerName)
                }
            })
    }

    //Navigate
    LaunchedEffect(uiState.isScoreSaved) {
        if (uiState.isScoreSaved) {
            viewModel.resetQuiz()
            onNavigateToRanking()
        }
    }

    Scaffold(
        topBar = {
            QuizQuestionTopAppBar(
                remainingTime = uiState.timeLeft, onBackClicked = onBackClick
            )
        }, containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            QuizProgressBar(
                totalSteps = uiState.questions.size, currentStep = uiState.currentIndex
            )

            Spacer(modifier = Modifier.height(20.dp))

            QuizText(
                text = currentQuestion.text,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            QuizAsyncImage(
                data = currentQuestion.imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.2f),
                        RoundedCornerShape(28.dp)
                    ),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.weight(1f))

            QuizOptionsGrid(
                options = currentQuestion.options,
                isShowingFeedback = uiState.isShowingFeedback,
                selectedOptionIndex = uiState.selectedOptionIndex,
                correctAnswerIndex = currentQuestion.correctAnswerIndex,
                onOptionClick = { index ->
                    if (!uiState.isShowingFeedback) {
                        viewModel.onOptionSelected(index)
                    }
                })
        }
    }
}

@Composable
fun SaveScoreDialog(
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
                OutlinedTextField(
                    value = playerName,
                    onValueChange = onNameChange,
                    placeholder = { QuizText("Your name...") },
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