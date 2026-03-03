package com.techun.dev.quizapp.data

import android.util.Log
import com.techun.dev.quizapp.data.dao.QuestionDao
import com.techun.dev.quizapp.data.dao.ScoreDao
import com.techun.dev.quizapp.data.entity.toDomain
import com.techun.dev.quizapp.data.utils.DataSource
import com.techun.dev.quizapp.domain.models.Question
import com.techun.dev.quizapp.domain.models.UserScore
import com.techun.dev.quizapp.domain.models.toEntity
import com.techun.dev.quizapp.domain.repository.QuizRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class QuizRepositoryImpl(
    private val questionDao: QuestionDao,
    private val scoreDao: ScoreDao
) : QuizRepository {
    override suspend fun getRandomQuestions(): List<Question> {
        val questions = questionDao.getRandomQuestions()
        Log.d("QuizRepo", "Preguntas obtenidas: ${questions.size}")
        return questions.map { it.toDomain() }
    }

    override suspend fun loadQuestion() {
        val count = questionDao.getCount()
        Log.d("QuizRepo", "Count en DB: $count")

        if (count == 0) {
            questionDao.insertAll(DataSource.mockQuestions.map { it.toEntity() })
            Log.d("QuizRepo", "Preguntas insertadas: ${DataSource.mockQuestions.size}")
        }
    }

    override suspend fun saveScore(userScore: UserScore) {
        scoreDao.insertScore(userScore.toEntity())
    }

    override fun getTopScores(): Flow<List<UserScore>> {
        return scoreDao.getTopScores().map { entities ->
            entities.map { it.toDomain() }
        }
    }
}