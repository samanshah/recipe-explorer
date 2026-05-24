package com.geekstudio.recipeexplorer.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class RecipeDetailResponseDto(
    val meals: List<RecipeDetailDto>?
)