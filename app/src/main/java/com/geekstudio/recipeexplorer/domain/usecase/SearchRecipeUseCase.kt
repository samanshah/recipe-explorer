package com.geekstudio.recipeexplorer.domain.usecase

import com.geekstudio.recipeexplorer.core.common.Resource
import com.geekstudio.recipeexplorer.domain.model.Recipe
import com.geekstudio.recipeexplorer.domain.repository.RecipeRepository
import javax.inject.Inject

class SearchRecipesUseCase @Inject constructor(
    private val repository: RecipeRepository
) {

    suspend operator fun invoke(
        query: String
    ) = repository.searchRecipes(query)

}