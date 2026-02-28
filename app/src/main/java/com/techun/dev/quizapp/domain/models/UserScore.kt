package com.techun.dev.quizapp.domain.models

data class UserScore(
    val id: Int = 0,
    val playerName: String,
    val points: Int,
    val date: Long = System.currentTimeMillis()
)