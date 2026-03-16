package com.powersurge9905.recipeexplorer.ui

import com.powersurge9905.recipeexplorer.model.Recipe

data class RecipeUiState(
    val recipes: List<Recipe> = emptyList(),
    val selectedRecipe: Recipe? = null,
    val isDetailOnlyOpen: Boolean = false
)