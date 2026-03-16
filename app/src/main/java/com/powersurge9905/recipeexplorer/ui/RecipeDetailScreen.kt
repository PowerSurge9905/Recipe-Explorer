package com.powersurge9905.recipeexplorer.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.powersurge9905.recipeexplorer.model.RecipeDataSource

@Composable
fun RecipeDetailScreen(
    recipeId: Int,
    modifier: Modifier
) {
    val recipe = RecipeDataSource.recipes.find { it.id == recipeId }

    if (recipe != null) {
        Column(modifier = modifier) {
            Text(
                text = recipe.name,
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = recipe.description,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    } else {
        Text(
            text = "Select a recipe",
            style = MaterialTheme.typography.titleLarge
        )

    }
}