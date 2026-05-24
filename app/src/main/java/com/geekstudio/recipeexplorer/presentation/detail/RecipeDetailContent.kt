package com.geekstudio.recipeexplorer.presentation.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.geekstudio.recipeexplorer.domain.model.RecipeDetail

@Composable
fun RecipeDetailContent(
    recipe: RecipeDetail
) {

    LazyColumn {

        item {

            AsyncImage(
                model = recipe.imageUrl,
                contentDescription = recipe.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),
                contentScale = ContentScale.Crop
            )

        }

        item {

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = recipe.title,
                    style = MaterialTheme
                        .typography
                        .headlineLarge
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                Text(
                    text = "${recipe.category} • ${recipe.area}"
                )

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                Text(
                    text = recipe.instructions
                )

            }

        }

    }

}