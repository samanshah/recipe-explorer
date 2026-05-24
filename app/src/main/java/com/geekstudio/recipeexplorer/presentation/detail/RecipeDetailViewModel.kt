package com.geekstudio.recipeexplorer.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.geekstudio.recipeexplorer.core.common.Resource
import com.geekstudio.recipeexplorer.domain.usecase.GetRecipeDetailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecipeDetailViewModel @Inject constructor(
    private val getRecipeDetailUseCase: GetRecipeDetailUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val recipeId: String =
        checkNotNull(
            savedStateHandle["recipeId"]
        )

    private val _state =
        MutableStateFlow<RecipeDetailUiState>(
            RecipeDetailUiState.Loading
        )

    val state = _state.asStateFlow()

    private val _isFavorite =
        MutableStateFlow(false)

    val isFavorite =
        _isFavorite.asStateFlow()

    init {

        loadRecipe()

    }

    private fun loadRecipe() {

        viewModelScope.launch {

            _state.value =
                RecipeDetailUiState.Loading

            when (
                val result =
                    getRecipeDetailUseCase(recipeId)
            ) {

                is Resource.Success -> {

                    _state.value =
                        RecipeDetailUiState.Success(
                            result.data
                        )

                }

                is Resource.Error -> {

                    _state.value =
                        RecipeDetailUiState.Error(
                            result.message
                        )

                }

                Resource.Loading -> Unit

            }

        }

    }

    fun retry() {

        loadRecipe()

    }

    fun toggleFavorite() {

        _isFavorite.update {
            !it
        }

    }

}