package com.techun.dev.quizapp.domain.models

enum class QuizMode(val timeSeconds: Int) {
    PRACTICE(30),
    EXAM(20),
    SPEED(10)
}