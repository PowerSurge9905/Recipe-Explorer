package com.powersurge9905.recipeexplorer.ui.util

import androidx.lifecycle.ViewModel
import com.powersurge9905.recipeexplorer.model.Recipe
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class RecipeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(
        Recipe(
            0,
            "",
            ""
        )
    )

    // Expose the state as a StateFlow
    val uiState: StateFlow<Recipe> = _uiState.asStateFlow()

    // Recipe setter
    fun setRecipe(
        recipe: Recipe
    ) {
        _uiState.value = recipe
    }
}