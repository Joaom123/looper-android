package com.joaorocha.looper.domain.strategy

import com.joaorocha.looper.domain.entity.StudyTopic
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class StrategyTest {

    @Test
    fun `FixedIntervalStrategy should schedule review in 3 days by default`() {
        val strategy = FixedIntervalStrategy()
        val lastReview = LocalDate.of(2023, 1, 1)
        val topic = StudyTopic(name = "Kotlin", lastReviewedAt = lastReview)
        
        val result = strategy.execute(listOf(topic))
        
        assertEquals(lastReview.plusDays(3), result.first().nextReviewAt)
    }

    @Test
    fun `ProgressiveIntervalStrategy should increase interval based on review count`() {
        val strategy = ProgressiveIntervalStrategy()
        val lastReview = LocalDate.of(2023, 1, 1)
        
        // Count 0 -> 1 day
        val t0 = StudyTopic(name = "T0", reviewCount = 0, lastReviewedAt = lastReview)
        assertEquals(lastReview.plusDays(1), strategy.execute(listOf(t0)).first().nextReviewAt)
        
        // Count 1 -> 2 days
        val t1 = StudyTopic(name = "T1", reviewCount = 1, lastReviewedAt = lastReview)
        assertEquals(lastReview.plusDays(2), strategy.execute(listOf(t1)).first().nextReviewAt)
        
        // Count 2 -> 4 days
        val t2 = StudyTopic(name = "T2", reviewCount = 2, lastReviewedAt = lastReview)
        assertEquals(lastReview.plusDays(4), strategy.execute(listOf(t2)).first().nextReviewAt)
        
        // Count 3 -> 8 days
        val t3 = StudyTopic(name = "T3", reviewCount = 3, lastReviewedAt = lastReview)
        assertEquals(lastReview.plusDays(8), strategy.execute(listOf(t3)).first().nextReviewAt)
    }

    @Test
    fun `Strategies should select topic with earliest next review`() {
        val strategy = FixedIntervalStrategy(intervalInDays = 1)
        val today = LocalDate.now()
        
        val t1 = StudyTopic(id = 1, name = "Older", lastReviewedAt = today.minusDays(5))
        val t2 = StudyTopic(id = 2, name = "Newer", lastReviewedAt = today.minusDays(2))
        
        val result = strategy.execute(listOf(t1, t2))
        
        assertEquals(1L, result.first().id)
    }
}
