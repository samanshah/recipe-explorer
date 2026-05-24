package com.geekstudio.recipeexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.geekstudio.recipeexplorer.core.ui.theme.RecipeExplorerTheme
import com.geekstudio.recipeexplorer.presentation.navigation.RecipeExplorerApp
import com.geekstudio.recipeexplorer.presentation.navigation.RecipeNavGraph
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            RecipeExplorerTheme {
                RecipeNavGraph()
            }
        }
    }
}