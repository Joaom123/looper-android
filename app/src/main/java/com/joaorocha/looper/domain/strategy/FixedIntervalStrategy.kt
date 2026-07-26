package com.joaorocha.looper.domain.strategy

import com.joaorocha.looper.domain.entity.StudyTopic
import java.time.LocalDate

class FixedIntervalStrategy(
    private val intervalInDays: Long = 3L
) : AlgorithmStrategy {

    override fun execute(topics: List<StudyTopic>): List<StudyTopic> {
        val today = LocalDate.now()

        return topics
            .filter { it.lastReviewedAt != today }
            .map { topic ->
                val lastReview = topic.lastReviewedAt ?: today
                val nextReview = lastReview.plusDays(intervalInDays)
                topic.copy(nextReviewAt = nextReview)
            }
            .sortedWith(
                compareBy(
                    { it.nextReviewAt },
                    { it.reviewCount }
                )
            )
    }
}
