package com.techun.dev.quizapp.data.database.utils

import androidx.room.TypeConverter
import kotlinx.serialization.json.Json

class QuizConverters {
    // Convertimos la lista a un String (JSON) para guardarlo en la celda de la DB
    @TypeConverter
    fun fromList(value: List<String>?): String? {
        return value?.let { Json.encodeToString(it) }
    }

    // Convertimos el String (JSON) de vuelta a una lista para la App
    @TypeConverter
    fun toList(value: String?): List<String>? {
        return value?.let { Json.decodeFromString<List<String>>(it) }
    }
}