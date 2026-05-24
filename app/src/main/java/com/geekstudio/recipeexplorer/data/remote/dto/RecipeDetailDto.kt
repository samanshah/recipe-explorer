package com.geekstudio.recipeexplorer.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RecipeDetailDto(

    @SerialName("idMeal")
    val id: String,

    @SerialName("strMeal")
    val title: String,

    @SerialName("strInstructions")
    val instructions: String,

    @SerialName("strMealThumb")
    val imageUrl: String,

    @SerialName("strCategory")
    val category: String,

    @SerialName("strArea")
    val area: String

)