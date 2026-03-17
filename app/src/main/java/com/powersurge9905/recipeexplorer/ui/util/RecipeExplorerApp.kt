package com.powersurge9905.recipeexplorer.ui.util

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.powersurge9905.recipeexplorer.model.Recipe

@Composable
fun RecipeExplorerApp(
    windowSize: WindowSizeClass,
    recipeViewModel: RecipeViewModel,
    seeDetails: (Recipe) -> Unit
) {

    when (windowSize.widthSizeClass) {
        WindowWidthSizeClass.Compact -> {
            Column() {
                RecipeListScreen(modifier = Modifier.fillMaxSize(), seeDetails)
            }
        }
        else -> {
            Row() {
                RecipeListScreen(
                    modifier = Modifier.weight(1f),
                    seeDetails
                )
                RecipeDetailScreen(
                    modifier = Modifier.weight(1f),
                    recipeViewModel
                )
            }
        }
    }
}