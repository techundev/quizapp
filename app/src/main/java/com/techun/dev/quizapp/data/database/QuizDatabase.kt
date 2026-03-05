package com.techun.dev.quizapp.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.techun.dev.quizapp.data.database.dao.QuestionDao
import com.techun.dev.quizapp.data.database.dao.ScoreDao
import com.techun.dev.quizapp.data.database.entity.QuestionEntity
import com.techun.dev.quizapp.data.database.entity.UserScoreEntity
import com.techun.dev.quizapp.data.database.utils.QuizConverters

@Database(
    entities = [QuestionEntity::class, UserScoreEntity::class], version = 1
)
@TypeConverters(QuizConverters::class)
abstract class QuizDatabase : RoomDatabase() {
    abstract fun questionDao(): QuestionDao
    abstract fun scoreDao(): ScoreDao
}