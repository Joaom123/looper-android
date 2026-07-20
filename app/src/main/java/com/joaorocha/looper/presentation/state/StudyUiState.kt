package com.joaorocha.looper.presentation.state

import com.joaorocha.looper.domain.entity.StudyTopic

data class StudyUiState(
    val topics: List<StudyTopic> = emptyList(),
    val nextTopic: StudyTopic? = null,
    val isLoading: Boolean = false
)
