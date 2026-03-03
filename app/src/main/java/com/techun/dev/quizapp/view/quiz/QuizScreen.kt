package com.techun.dev.quizapp.view.quiz

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.imageLoader
import coil3.request.CachePolicy
import coil3.request.ImageRequest
import com.techun.dev.quizapp.view.core.components.QuizAsyncImage
import com.techun.dev.quizapp.view.core.components.QuizText
import com.techun.dev.quizapp.view.quiz.components.QuizErrorScreen
import com.techun.dev.quizapp.view.quiz.components.QuizExitDialog
import com.techun.dev.quizapp.view.quiz.components.QuizOptionsGrid
import com.techun.dev.quizapp.view.quiz.components.QuizProgressBar
import com.techun.dev.quizapp.view.quiz.components.QuizQuestionTopAppBar
import com.techun.dev.quizapp.view.quiz.components.QuizSaveScoreDialog
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun QuizScreen(
    viewModel: QuizViewModel = koinViewModel(),
    onNavigateToRanking: () -> Unit,
    onBackClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.loadQuestions()
    }

    when {
        uiState.isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        uiState.errorMessage != null -> {
            QuizErrorScreen(
                errorMessage = uiState.errorMessage!!, onBackClick = {
                    viewModel.resetQuiz()
                    onBackClick()
                })
        }

        else -> {
            val currentQuestion = uiState.questions[uiState.currentIndex]
            val context = LocalContext.current

            LaunchedEffect(uiState.currentIndex) {
                val nextIndex = uiState.currentIndex + 1
                if (nextIndex < uiState.questions.size) {
                    val nextImageUrl = uiState.questions[nextIndex].imageUrl
                    val request = ImageRequest.Builder(context).data(nextImageUrl)
                        .diskCachePolicy(CachePolicy.ENABLED).build()
                    context.imageLoader.enqueue(request)
                }
            }

            LaunchedEffect(uiState.isScoreSaved) {
                if (uiState.isScoreSaved) {
                    onNavigateToRanking()
                    viewModel.resetQuiz()
                }
            }

            BackHandler {
                viewModel.onExitRequested()
            }

            if (uiState.showExitDialog) {
                QuizExitDialog(onConfirm = {
                    viewModel.onExitDismissed()
                    viewModel.resetQuiz()
                    onBackClick()
                }, onDismiss = {
                    viewModel.onExitDismissed()
                })
            }

            Scaffold(
                topBar = {
                    QuizQuestionTopAppBar(
                        remainingTime = uiState.timeLeft,
                        onBackClicked = { viewModel.onExitRequested() })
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
                            viewModel.onOptionSelected(index)
                        })
                }

                if (uiState.isQuizFinished) {
                    QuizSaveScoreDialog(
                        totalScore = uiState.totalScore,
                        playerName = uiState.playerName,
                        onNameChange = { viewModel.onPlayerNameChanged(it) },
                        onConfirm = {
                            if (uiState.playerName.isNotBlank()) {
                                viewModel.saveScore()
                            }
                        })
                }
            }
        }
    }
}