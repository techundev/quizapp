package com.techun.dev.quizapp.domain.models

import com.techun.dev.quizapp.data.database.entity.QuestionEntity

data class Question(
    val text: String,
    val imageUrl: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)

fun Question.toEntity() = QuestionEntity(
    text = text,
    imageUrl = imageUrl,
    options = options,
    correctAnswerIndex = correctAnswerIndex
)