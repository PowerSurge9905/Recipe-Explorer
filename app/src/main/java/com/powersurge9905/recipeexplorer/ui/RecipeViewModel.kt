package com.powersurge9905.recipeexplorer.ui

import androidx.lifecycle.ViewModel
import com.powersurge9905.recipeexplorer.model.Recipe
import com.powersurge9905.recipeexplorer.model.RecipeDataSource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class RecipeViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(RecipeUiState())
    val uiState: StateFlow<RecipeUiState> = _uiState.asStateFlow()

    init {
        _uiState.update { it.copy(recipes = RecipeDataSource.recipes) }
    }

    fun selectedRecipe(recipe: Recipe) {
        _uiState.update {
            it.copy(
                selectedRecipe = recipe,
                isDetailOnlyOpen = true
            )
        }
    }

    fun getRecipeById(recipeId: Int) {
        val recipe = RecipeDataSource.recipes.find { it.id == recipeId }
        _uiState.update {
            it.copy(
                selectedRecipe = recipe,
                isDetailOnlyOpen = true
            )
    }
}