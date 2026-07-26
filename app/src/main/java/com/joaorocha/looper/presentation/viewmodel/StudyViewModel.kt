package com.joaorocha.looper.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joaorocha.looper.domain.entity.StudyTopic
import com.joaorocha.looper.domain.repository.StudyRepository
import com.joaorocha.looper.domain.usecase.GetNextStudyTopicUseCase
import com.joaorocha.looper.presentation.state.StudyUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class StudyViewModel @Inject constructor(
    private val repository: StudyRepository,
    private val getNextStudyTopicUseCase: GetNextStudyTopicUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(StudyUiState())
    val uiState: StateFlow<StudyUiState> = _uiState.asStateFlow()

    init {
        loadTopics()
    }

    private fun loadTopics() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            repository.getAllTopics().collect { topics ->
                val upcomingTopics = getNextStudyTopicUseCase(topics)
                _uiState.update { 
                    it.copy(
                        topics = topics,
                        upcomingTopics = upcomingTopics,
                        isLoading = false
                    )
                }
            }
        }
    }

    fun addTopic(name: String) {
        viewModelScope.launch {
            val newTopic = StudyTopic(name = name)
            repository.saveTopic(newTopic)
        }
    }

    fun completeReview(topic: StudyTopic) {
        viewModelScope.launch {
            val updatedTopic = topic.copy(
                reviewCount = topic.reviewCount + 1,
                lastReviewedAt = LocalDate.now()
            )
            repository.updateTopic(updatedTopic)
        }
    }

    fun deleteTopic(topic: StudyTopic) {
        viewModelScope.launch {
            repository.deleteTopic(topic)
        }
    }
}
