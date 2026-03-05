package com.techun.dev.quizapp.view.quiz.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.techun.dev.quizapp.domain.models.OptionState

@Composable
fun QuizOptionsGrid(
    options: List<String>,
    onOptionClick: (Int) -> Unit,
    isShowingFeedback: Boolean,
    selectedOptionIndex: Int?,
    correctAnswerIndex: Int
) {
    Column(
        modifier = Modifier.padding(bottom = 32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        options.chunked(2).forEachIndexed { rowIndex, rowOptions ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowOptions.forEachIndexed { colIndex, optionText ->
                    val actualIndex = (rowIndex * 2) + colIndex

                    val optionState = when {
                        !isShowingFeedback -> OptionState.Neutral
                        actualIndex == correctAnswerIndex -> OptionState.Correct
                        actualIndex == selectedOptionIndex -> OptionState.Incorrect
                        else -> OptionState.Disabled
                    }

                    QuizOptionButton(
                        text = optionText,
                        optionState = optionState,
                        modifier = Modifier.weight(1f),
                        onClick = { onOptionClick(actualIndex) },
                    )
                }
            }
        }
    }
}