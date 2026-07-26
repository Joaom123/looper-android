package com.joaorocha.looper.domain.strategy

import com.joaorocha.looper.domain.entity.StudyTopic
import java.time.LocalDate
import kotlin.math.pow

class ProgressiveIntervalStrategy : AlgorithmStrategy {

    override fun execute(topics: List<StudyTopic>): List<StudyTopic> {
        val today = LocalDate.now()
        return topics
            .filter { it.lastReviewedAt != today }
            .map { topic ->
                val lastReview = topic.lastReviewedAt ?: LocalDate.MIN
                val interval = progressiveInterval(topic.reviewCount)
                val nextReview = lastReview.plusDays(interval)
                topic.copy(nextReviewAt = nextReview)
            }
            .sortedWith(
                compareBy(
                    { it.nextReviewAt },
                    { it.reviewCount }
                )
            )
    }

    private fun progressiveInterval(reviewCount: Int): Long {
        return when (reviewCount) {
            0 -> 1L
            1 -> 2L
            2 -> 4L
            3 -> 8L
            else -> (2.0.pow(reviewCount.toDouble()))
                .toLong()
                .coerceAtMost(64L)
        }
    }
}
