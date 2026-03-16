package com.powersurge9905.recipeexplorer.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.powersurge9905.recipeexplorer.model.Recipe

@Composable
fun RecipeListScreen(
    recipeList: List<Recipe>,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier.padding(16.dp)
    ) {
        items(
            items = recipeList,
            key = { recipe -> recipe.id }
        ) { recipe ->
            RecipeListItem(
                recipeName = recipe.name,
                recipeDescription = recipe.description
            )
        }
    }
}

@Composable
fun RecipeListItem(
    recipeName: String,
    recipeDescription: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = recipeName,
            style = MaterialTheme.typography.titleLarge
        )
        Text(
            text = recipeDescription,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}