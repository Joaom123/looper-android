package com.joaorocha.looper.domain.repository

import com.joaorocha.looper.domain.entity.StudyTopic
import kotlinx.coroutines.flow.Flow

interface StudyRepository {
    fun getAllTopics(): Flow<List<StudyTopic>>
    suspend fun saveTopic(topic: StudyTopic)
    suspend fun updateTopic(topic: StudyTopic)
    suspend fun deleteTopic(topic: StudyTopic)
}
