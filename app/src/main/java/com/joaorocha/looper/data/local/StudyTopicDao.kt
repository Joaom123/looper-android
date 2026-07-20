package com.joaorocha.looper.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyTopicDao {
    @Query("SELECT * FROM study_topics")
    fun getAllTopics(): Flow<List<StudyTopicEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTopic(topic: StudyTopicEntity)

    @Update
    suspend fun updateTopic(topic: StudyTopicEntity)

    @Delete
    suspend fun deleteTopic(topic: StudyTopicEntity)
}
