package com.techun.dev.quizapp.view.core.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape

@Composable
fun QuizTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String = "",
    shape: Shape = MaterialTheme.shapes.medium,
) {
    OutlinedTextField(modifier = modifier, shape = shape, label = {
        QuizText(
            text = label,
        )
    }, value = value, onValueChange = { onValueChange(it) })
}