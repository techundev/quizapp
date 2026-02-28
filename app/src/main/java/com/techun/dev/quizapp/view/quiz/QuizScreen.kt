package com.techun.dev.quizapp.view.quiz

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.techun.dev.quizapp.core.components.QuizAsyncImage
import com.techun.dev.quizapp.core.components.QuizText
import com.techun.dev.quizapp.domain.models.Question
import com.techun.dev.quizapp.view.quiz.components.QuizOptionsGrid
import com.techun.dev.quizapp.view.quiz.components.QuizProgressBar
import com.techun.dev.quizapp.view.quiz.components.QuizQuestionTopAppBar

@Composable
fun QuizScreen(
    currentQuestion: Question,
    currentIndex: Int,
    totalQuestions: Int,
    remainingTime: Int,
    onBackClick: () -> Unit,
    onOptionSelected: (String) -> Unit
) {
    Scaffold(
        topBar = {
            QuizQuestionTopAppBar(
                remainingTime = remainingTime, onBackClicked = onBackClick
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            QuizProgressBar(totalSteps = totalQuestions, currentStep = currentIndex)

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
                onOptionClick = onOptionSelected
            )
        }
    }
}