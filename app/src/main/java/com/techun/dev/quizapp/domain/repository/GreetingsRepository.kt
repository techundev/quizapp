package com.techun.dev.quizapp.domain.repository

import kotlinx.coroutines.flow.Flow

interface GreetingsRepository {
    fun getLastOpenDate(): Flow<String?>
    suspend fun saveLastOpenDate(date: String)
}