package com.techun.dev.quizapp.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.techun.dev.quizapp.data.entity.QuestionEntity
import com.techun.dev.quizapp.utils.QuizConverters

@Database(
    entities = [QuestionEntity::class], version = 1
)
@TypeConverters(QuizConverters::class)
abstract class QuizDatabase : RoomDatabase() {
    abstract fun questionDao(): QuestionDao
}