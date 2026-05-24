package com.geekstudio.recipeexplorer.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.geekstudio.recipeexplorer.core.common.Resource
import com.geekstudio.recipeexplorer.domain.repository.RecipeRepository
import com.geekstudio.recipeexplorer.domain.usecase.SearchRecipesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val searchRecipesUseCase: SearchRecipesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(
        HomeUiState()
    )

    val state = _state.asStateFlow()

    private val _events = Channel<HomeUiEvent>()

    val events = _events.receiveAsFlow()

    private val searchQuery =
        MutableStateFlow("")

    private var lastQuery = "chicken"

    init {

        observeSearchQuery()

        onSearchQueryChange(lastQuery)

    }

    private fun observeSearchQuery() {

        viewModelScope.launch {

            searchQuery
                .debounce(500)
                .distinctUntilChanged()
                .collectLatest { query ->

                    if (query.isNotBlank()) {

                        searchRecipes(query)

                    }

                }

        }

    }

    fun onSearchQueryChange(
        query: String
    ) {

        searchQuery.value = query

    }

    fun retry() {

        searchRecipes(lastQuery)

    }

    private fun searchRecipes(
        query: String
    ) {

        lastQuery = query

        viewModelScope.launch {

            _state.update {
                it.copy(
                    isLoading = true
                )
            }

            when (
                val result =
                    searchRecipesUseCase(query)
            ) {

                is Resource.Success -> {

                    _state.update {

                        it.copy(
                            recipes = result.data,
                            isLoading = false
                        )

                    }

                }

                is Resource.Error -> {

                    _state.update {

                        it.copy(
                            isLoading = false
                        )

                    }

                    _events.send(
                        HomeUiEvent.ShowSnackbar(
                            result.message
                        )
                    )

                }

                Resource.Loading -> Unit

            }

        }

    }

}