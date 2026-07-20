package com.joaorocha.looper.domain.strategy

import com.joaorocha.looper.domain.entity.StudyTopic
import java.time.LocalDate

class FixedIntervalStrategy(
    private val intervalInDays: Long = 3L
) : AlgorithmStrategy {

    override fun execute(topics: List<StudyTopic>): StudyTopic {
        val today = LocalDate.now()

        return topics
            .map { topic ->
                val lastReview = topic.lastReviewedAt ?: LocalDate.MIN
                val nextReview = lastReview.plusDays(intervalInDays)
                topic.copy(nextReviewAt = nextReview)
            }
            .sortedWith(
                compareBy(
                    { it.nextReviewAt },
                    { it.reviewCount }
                )
            )
            .first()
    }
}
