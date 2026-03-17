package com.powersurge9905.recipeexplorer.ui.util

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailScreen(
    modifier: Modifier = Modifier,
    viewModel: RecipeViewModel,
) {
    // Get recipe from viewModel
    val recipeData = viewModel.uiState.collectAsStateWithLifecycle()

    val recipe = recipeData.value

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    // If no recipe has been selected, show "Recipe Explorer" as details title
                    val title: String = recipe.name.ifEmpty {
                        "Recipe Explorer"
                    }

                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            )
        },
        modifier = modifier
    ) { paddingValues ->
        Column(
            modifier = modifier.fillMaxSize().padding(paddingValues).padding(16.dp)
        ) {
            // If no recipe has been selected, show "Select a recipe" as details description
            val description: String = recipe.description.ifEmpty {
                "Select a recipe"
            }
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}