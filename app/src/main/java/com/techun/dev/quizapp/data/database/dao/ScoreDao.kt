package com.techun.dev.quizapp.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.techun.dev.quizapp.data.database.entity.UserScoreEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ScoreDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertScore(score: UserScoreEntity)

    @Query("SELECT * FROM UserScoreEntity ORDER BY points DESC LIMIT 10")
    fun getTopScores(): Flow<List<UserScoreEntity>>
}