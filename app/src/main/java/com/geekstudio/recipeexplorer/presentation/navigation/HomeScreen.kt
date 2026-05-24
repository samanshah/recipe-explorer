package com.geekstudio.recipeexplorer.presentation.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.geekstudio.recipeexplorer.core.ui.EmptyState
import com.geekstudio.recipeexplorer.presentation.home.HomeUiEvent
import com.geekstudio.recipeexplorer.presentation.home.HomeViewModel
import com.geekstudio.recipeexplorer.presentation.home.components.RecipeCard
import com.geekstudio.recipeexplorer.presentation.home.components.RecipeCardShimmer
import com.geekstudio.recipeexplorer.presentation.home.components.SearchBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onRecipeClick: (String) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {

    val state by viewModel.state
        .collectAsStateWithLifecycle()

    var query by rememberSaveable {
        mutableStateOf("")
    }

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    LaunchedEffect(Unit) {

        viewModel.events.collect { event ->

            when (event) {

                is HomeUiEvent.ShowSnackbar -> {

                    snackbarHostState.showSnackbar(
                        event.message
                    )

                }

            }

        }

    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(snackbarHostState)
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            SearchBar (
                value = query,
                onValueChange = {

                    query = it

                    viewModel.onSearchQueryChange(it)

                }
            )

            AnimatedVisibility(
                visible = state.recipes.isEmpty() &&
                        !state.isLoading
            ) {

                EmptyState(
                    message = "No recipes found"
                )

            }

            if (state.isLoading) {

                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement =
                        Arrangement.spacedBy(16.dp)
                ) {

                    items(5) {

                        RecipeCardShimmer()

                    }

                }

            } else {

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement =
                        Arrangement.spacedBy(16.dp)
                ) {

                    items(
                        items = state.recipes,
                        key = { it.id }
                    ) { recipe ->

                        RecipeCard(
                            recipe = recipe,
                            onClick = {

                                onRecipeClick(recipe.id)

                            }
                        )

                    }

                }

            }

        }

    }

}