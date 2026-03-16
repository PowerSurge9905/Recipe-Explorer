package com.powersurge9905.recipeexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.powersurge9905.recipeexplorer.ui.RecipeDetailScreen
import com.powersurge9905.recipeexplorer.ui.RecipeListScreen
import androidx.compose.ui.platform.LocalLayoutDirection
import com.powersurge9905.recipeexplorer.model.RecipeDataSource
import com.powersurge9905.recipeexplorer.ui.RecipeViewModel
import com.powersurge9905.recipeexplorer.ui.theme.RecipeExplorerTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecipeExplorerTheme {
                val layoutDirection = LocalLayoutDirection.current
                Surface (
                ) {
                    val windowSize = calculateWindowSizeClass(this)
                }
            }
        }
    }
}

@Composable
fun RecipeExplorerApp(
    modifier: Modifier = Modifier,
    windowSize: WindowWidthSizeClass,
    recipeViewModel: RecipeViewModel = RecipeViewModel()
) {
    val recipeList = RecipeDataSource.recipes

    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
            Surface(
                modifier = modifier.fillMaxSize()
            ) {
                RecipeListScreen(
                    recipeList = recipeList
                )
            }
        }
        else -> {
            Surface(
                modifier = modifier.fillMaxSize()
            ) {
                Row() {
                    RecipeListScreen(
                        recipeList = recipeList,
                        modifier = Modifier.weight(1f)
                    )
                    RecipeDetailScreen(
                        modifier = Modifier.weight(1f),
                        recipeId = 1
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun RecipePreview() {
    RecipeExplorerTheme {
        val layoutDirection = LocalLayoutDirection.current
        Surface (
        ) {
            RecipeExplorerApp(
                windowSize = WindowWidthSizeClass.Expanded
            )
        }
    }
}