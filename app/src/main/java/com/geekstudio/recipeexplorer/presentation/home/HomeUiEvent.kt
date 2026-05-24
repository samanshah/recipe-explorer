package com.geekstudio.recipeexplorer.presentation.home

sealed interface HomeUiEvent {

    data class ShowSnackbar(
        val message: String
    ) : HomeUiEvent

}