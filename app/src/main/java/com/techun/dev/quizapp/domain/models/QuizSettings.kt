package com.techun.dev.quizapp.domain.models

data class QuizSettings(
    val mode: QuizMode = QuizMode.PRACTICE,
    val questionCount: Int = 10,
    val language: AppLanguage = AppLanguage.SPANISH
)
