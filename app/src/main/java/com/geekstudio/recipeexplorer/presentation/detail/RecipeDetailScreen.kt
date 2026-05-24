package com.geekstudio.recipeexplorer.presentation.detail

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.geekstudio.recipeexplorer.core.ui.ErrorView
import com.geekstudio.recipeexplorer.core.ui.LoadingView

@Composable
fun DetailScreen(
    viewModel: RecipeDetailViewModel = hiltViewModel()
) {

    val state by viewModel.state
        .collectAsStateWithLifecycle()

    Scaffold(

        floatingActionButton = {

            FloatingActionButton(
                onClick = {
                    viewModel.toggleFavorite()
                }
            ) {

                Icon(
                    imageVector =
                        Icons.Default.Favorite,
                    contentDescription = null
                )

            }

        }

    ) { contentPadding ->
        val padding = contentPadding
        when (
            val currentState = state
        ) {

            is RecipeDetailUiState.Loading -> {

                LoadingView()

            }

            is RecipeDetailUiState.Error -> {

                ErrorView(
                    message = currentState.message,
                    onRetry = {
                        viewModel.retry()
                    }
                )

            }

            is RecipeDetailUiState.Success -> {

                RecipeDetailContent(
                    recipe = currentState.recipe
                )

            }

        }

    }

}