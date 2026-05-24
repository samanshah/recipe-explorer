package com.geekstudio.recipeexplorer.data.remote.mapper

import com.geekstudio.recipeexplorer.data.remote.dto.RecipeDetailDto
import com.geekstudio.recipeexplorer.domain.model.RecipeDetail

fun RecipeDetailDto.toDomain(): RecipeDetail {

    return RecipeDetail(
        id = id,
        title = title,
        instructions = instructions,
        imageUrl = imageUrl,
        category = category,
        area = area
    )

}