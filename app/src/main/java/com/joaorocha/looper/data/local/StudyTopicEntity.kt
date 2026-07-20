package com.joaorocha.looper.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.joaorocha.looper.domain.entity.StudyTopic
import java.time.LocalDate

@Entity(tableName = "study_topics")
data class StudyTopicEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val reviewCount: Int,
    val lastReviewedAt: LocalDate?,
    val nextReviewAt: LocalDate?
) {
    fun toDomain(): StudyTopic = StudyTopic(
        id = id,
        name = name,
        reviewCount = reviewCount,
        lastReviewedAt = lastReviewedAt,
        nextReviewAt = nextReviewAt
    )

    companion object {
        fun fromDomain(topic: StudyTopic): StudyTopicEntity = StudyTopicEntity(
            id = topic.id,
            name = topic.name,
            reviewCount = topic.reviewCount,
            lastReviewedAt = topic.lastReviewedAt,
            nextReviewAt = topic.nextReviewAt
        )
    }
}
