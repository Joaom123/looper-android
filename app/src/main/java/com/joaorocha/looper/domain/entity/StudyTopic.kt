package com.joaorocha.looper.domain.entity

import java.time.LocalDate

data class StudyTopic(
    val id: Long = 0,
    val name: String,
    val reviewCount: Int = 0,
    val lastReviewedAt: LocalDate? = null,
    val nextReviewAt: LocalDate? = null
)
