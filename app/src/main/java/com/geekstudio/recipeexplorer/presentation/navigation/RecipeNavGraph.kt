package com.geekstudio.recipeexplorer.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.geekstudio.recipeexplorer.presentation.detail.DetailScreen

@Composable
fun RecipeNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {

        composable(Screen.Home.route) {

            HomeScreen(
                onRecipeClick = { recipeId ->

                    navController.navigate(
                        Screen.Detail.createRoute(recipeId)
                    )

                }
            )

        }

        composable(
            route = Screen.Detail.route,
            arguments = listOf(
                navArgument("recipeId") {
                    type = NavType.StringType
                }
            )
        ) {

            DetailScreen()

        }

    }

}