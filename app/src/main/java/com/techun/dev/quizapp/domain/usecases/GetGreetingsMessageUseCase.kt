package com.techun.dev.quizapp.domain.usecases

import com.techun.dev.quizapp.domain.models.GreetingsType
import com.techun.dev.quizapp.domain.repository.GreetingsRepository
import kotlinx.coroutines.flow.first
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class GetGreetingsMessageUseCase(
    private val repository: GreetingsRepository
) {
    suspend operator fun invoke(): GreetingsType {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            .format(Calendar.getInstance().time)
        val lastDate = repository.getLastOpenDate().first()
        repository.saveLastOpenDate(today)
        return if (lastDate == null || lastDate == today) GreetingsType.WELCOME
        else GreetingsType.WELCOME_BACK
    }
}