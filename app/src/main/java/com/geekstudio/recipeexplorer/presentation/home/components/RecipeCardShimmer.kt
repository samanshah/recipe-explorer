package com.geekstudio.recipeexplorer.presentation.home.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.valentinilk.shimmer.shimmer

@Composable
fun RecipeCardShimmer() {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shimmer()
    ) {

        Column {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .background(Color.LightGray)
            )

            Spacer(
                modifier = Modifier.height(16.dp)
            )

        }

    }

}