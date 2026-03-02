package com.techun.dev.quizapp.domain.models

data class Question(
    val id: Int? = 0,
    val text: String,
    val imageUrl: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)