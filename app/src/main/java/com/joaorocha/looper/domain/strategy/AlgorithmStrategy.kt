package com.joaorocha.looper.domain.strategy

import com.joaorocha.looper.domain.entity.StudyTopic

interface AlgorithmStrategy {
    fun execute(topics: List<StudyTopic>): List<StudyTopic>
}
