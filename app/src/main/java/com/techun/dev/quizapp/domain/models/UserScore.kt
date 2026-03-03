package com.techun.dev.quizapp.domain.models

import com.techun.dev.quizapp.data.database.entity.UserScoreEntity

data class UserScore(
    val playerName: String,
    val points: Int,
    val createdAt: Long = System.currentTimeMillis()
)

fun UserScore.toEntity() = UserScoreEntity(
    playerName = playerName,
    points = points,
    date = createdAt
)