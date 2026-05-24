package com.geekstudio.recipeexplorer.data.remote.api

import com.geekstudio.recipeexplorer.data.remote.dto.RecipeDetailResponseDto
import com.geekstudio.recipeexplorer.data.remote.dto.RecipeResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface RecipeApi {

    @GET("search.php")
    suspend fun searchRecipes(
        @Query("s")
        query: String
    ): RecipeResponseDto

    @GET("lookup.php")
    suspend fun getRecipeDetail(
        @Query("i")
        id: String
    ): RecipeDetailResponseDto
}