package com.joaorocha.looper.domain.usecase

import com.joaorocha.looper.domain.entity.StudyTopic
import com.joaorocha.looper.domain.strategy.AlgorithmStrategy
import javax.inject.Inject

class GetNextStudyTopicUseCase @Inject constructor(
    private val strategy: AlgorithmStrategy
) {
    operator fun invoke(topics: List<StudyTopic>): List<StudyTopic> {
        if (topics.isEmpty()) return emptyList()
        return strategy.execute(topics)
    }
}
