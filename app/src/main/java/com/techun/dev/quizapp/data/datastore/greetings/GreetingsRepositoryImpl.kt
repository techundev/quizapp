package com.techun.dev.quizapp.data.datastore.greetings

import com.techun.dev.quizapp.domain.repository.GreetingsRepository
import kotlinx.coroutines.flow.Flow

class GreetingsRepositoryImpl(
    private val dataStore: GreetingsDataStore
) : GreetingsRepository {
    override fun getLastOpenDate(): Flow<String?> = dataStore.lastOpenDateFlow

    override suspend fun saveLastOpenDate(date: String) = dataStore.saveLastOpenDate(date)
}