package com.joaorocha.looper.data.repository

import com.joaorocha.looper.data.local.StudyTopicDao
import com.joaorocha.looper.data.local.StudyTopicEntity
import com.joaorocha.looper.domain.entity.StudyTopic
import com.joaorocha.looper.domain.repository.StudyRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class StudyRepositoryImpl @Inject constructor(
    private val dao: StudyTopicDao
) : StudyRepository {

    override fun getAllTopics(): Flow<List<StudyTopic>> {
        return dao.getAllTopics().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun saveTopic(topic: StudyTopic) {
        dao.insertTopic(StudyTopicEntity.fromDomain(topic))
    }

    override suspend fun updateTopic(topic: StudyTopic) {
        dao.updateTopic(StudyTopicEntity.fromDomain(topic))
    }

    override suspend fun deleteTopic(topic: StudyTopic) {
        dao.deleteTopic(StudyTopicEntity.fromDomain(topic))
    }
}
