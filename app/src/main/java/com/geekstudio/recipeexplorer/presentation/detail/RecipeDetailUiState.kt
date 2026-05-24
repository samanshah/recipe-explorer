package com.geekstudio.recipeexplorer.presentation.detail

import com.geekstudio.recipeexplorer.domain.model.RecipeDetail

sealed interface RecipeDetailUiState {

    data object Loading : RecipeDetailUiState

    data class Success(
        val recipe: RecipeDetail
    ) : RecipeDetailUiState

    data class Error(
        val message: String
    ) : RecipeDetailUiState

}