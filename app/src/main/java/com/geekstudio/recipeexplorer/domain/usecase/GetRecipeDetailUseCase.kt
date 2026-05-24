package com.geekstudio.recipeexplorer.domain.usecase

import com.geekstudio.recipeexplorer.domain.repository.RecipeRepository
import javax.inject.Inject

class GetRecipeDetailUseCase @Inject constructor(
    private val repository: RecipeRepository
) {

    suspend operator fun invoke(
        id: String
    ) = repository.getRecipeDetail(id)

}