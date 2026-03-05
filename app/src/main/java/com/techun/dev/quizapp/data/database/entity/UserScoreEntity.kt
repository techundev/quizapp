package com.techun.dev.quizapp.data.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.techun.dev.quizapp.domain.models.UserScore

@Entity(tableName = "UserScoreEntity")
data class UserScoreEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val playerName: String,
    val points: Int,
    val date: Long = System.currentTimeMillis()
)

fun UserScoreEntity.toDomain() = UserScore(
    playerName = playerName,
    points = points,
    createdAt = date
)