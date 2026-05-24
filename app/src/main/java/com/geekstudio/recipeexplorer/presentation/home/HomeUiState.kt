package com.geekstudio.recipeexplorer.presentation.home

import com.geekstudio.recipeexplorer.domain.model.Recipe

data class HomeUiState(

    val recipes: List<Recipe> = emptyList(),

    val isLoading: Boolean = false

)