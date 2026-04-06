package com.example.logronocityguide.ui

import androidx.lifecycle.ViewModel
import com.example.logronocityguide.data.LogronoRepository
import com.example.logronocityguide.model.LogronoCategory
import com.example.logronocityguide.model.Recommendation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class LogronoUiState(
    val selectedCategoryId: String = LogronoCategory.PINCHOS.id,
    val selectedRecommendationId: String = LogronoRepository
        .recommendationsFor(LogronoCategory.PINCHOS.id)
        .first()
        .id,
)

class LogronoViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LogronoUiState())
    val uiState: StateFlow<LogronoUiState> = _uiState.asStateFlow()

    val categories = LogronoRepository.categories

    fun selectCategory(categoryId: String) {
        val firstRecommendation = LogronoRepository.recommendationsFor(categoryId).first()
        _uiState.update {
            it.copy(
                selectedCategoryId = categoryId,
                selectedRecommendationId = firstRecommendation.id,
            )
        }
    }

    fun selectRecommendation(recommendationId: String) {
        _uiState.update { it.copy(selectedRecommendationId = recommendationId) }
    }

    fun selectedCategory(): LogronoCategory = LogronoCategory.fromId(uiState.value.selectedCategoryId)

    fun recommendationsForSelectedCategory(): List<Recommendation> =
        LogronoRepository.recommendationsFor(uiState.value.selectedCategoryId)

    fun selectedRecommendation(): Recommendation =
        LogronoRepository.recommendation(
            categoryId = uiState.value.selectedCategoryId,
            recommendationId = uiState.value.selectedRecommendationId,
        )
}
