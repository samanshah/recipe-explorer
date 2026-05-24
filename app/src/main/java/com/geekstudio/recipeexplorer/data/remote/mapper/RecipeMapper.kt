package com.geekstudio.recipeexplorer.data.remote.mapper

import com.geekstudio.recipeexplorer.data.remote.dto.RecipeDto
import com.geekstudio.recipeexplorer.domain.model.Recipe


fun RecipeDto.toDomain(): Recipe {

    return Recipe(
        id = id,
        title = title,
        imageUrl = imageUrl
    )

}