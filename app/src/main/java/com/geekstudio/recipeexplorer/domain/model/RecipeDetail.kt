package com.geekstudio.recipeexplorer.domain.model

data class RecipeDetail(

    val id: String,

    val title: String,

    val instructions: String,

    val imageUrl: String,

    val category: String,

    val area: String

)