package com.techun.dev.quizapp.data.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.techun.dev.quizapp.domain.models.Question

@Entity(tableName = "QuestionEntity")
data class QuestionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val text: String,
    val imageUrl: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)

fun QuestionEntity.toDomain() = Question(
    text = text,
    imageUrl = imageUrl,
    options = options,
    correctAnswerIndex = correctAnswerIndex
)