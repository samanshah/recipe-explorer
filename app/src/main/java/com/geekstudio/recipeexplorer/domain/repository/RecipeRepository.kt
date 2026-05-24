package com.geekstudio.recipeexplorer.domain.repository

import com.geekstudio.recipeexplorer.core.common.Resource
import com.geekstudio.recipeexplorer.domain.model.Recipe
import com.geekstudio.recipeexplorer.domain.model.RecipeDetail

interface RecipeRepository {

    suspend fun searchRecipes(
        query: String
    ): Resource<List<Recipe>>

    suspend fun getRecipeDetail(
        id: String
    ): Resource<RecipeDetail>
}