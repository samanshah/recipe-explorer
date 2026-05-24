package com.geekstudio.recipeexplorer.data.repository

import com.geekstudio.recipeexplorer.core.common.Resource
import com.geekstudio.recipeexplorer.core.common.safeApiCall
import com.geekstudio.recipeexplorer.data.remote.api.RecipeApi
import com.geekstudio.recipeexplorer.data.remote.mapper.toDomain
import com.geekstudio.recipeexplorer.domain.model.Recipe
import com.geekstudio.recipeexplorer.domain.model.RecipeDetail
import com.geekstudio.recipeexplorer.domain.repository.RecipeRepository
import javax.inject.Inject

class RecipeRepositoryImpl @Inject constructor(
    private val api: RecipeApi
) : RecipeRepository {
    override suspend fun searchRecipes(
        query: String
    ): Resource<List<Recipe>> {

        return safeApiCall {

            api.searchRecipes(query)
                .meals
                ?.map { it.toDomain() }
                ?: emptyList()

        }

    }

    override suspend fun getRecipeDetail(
        id: String
    ): Resource<RecipeDetail> {

        return safeApiCall {

            api.getRecipeDetail(id)
                .meals
                ?.first()
                ?.toDomain()
                ?: throw Exception("Recipe not found")

        }

    }

}