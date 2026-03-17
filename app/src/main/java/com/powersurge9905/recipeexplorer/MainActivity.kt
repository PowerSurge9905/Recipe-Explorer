package com.powersurge9905.recipeexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.powersurge9905.recipeexplorer.model.Recipe
import com.powersurge9905.recipeexplorer.ui.theme.RecipeExplorerTheme
import com.powersurge9905.recipeexplorer.ui.util.RecipeDetailScreen
import com.powersurge9905.recipeexplorer.ui.util.RecipeExplorerApp
import com.powersurge9905.recipeexplorer.ui.util.RecipeViewModel

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecipeExplorerTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    // Prepare window size, nav controller, and view model
                    val windowSize = calculateWindowSizeClass(this)
                    val navController = rememberNavController()
                    val viewModel: RecipeViewModel = viewModel()

                    val seeDetails: (Recipe) -> Unit = { recipe: Recipe ->
                        viewModel.setRecipe(recipe)

                        // Check if the device is wider than 600 dp, display the list and details side by side if so
                        when (windowSize.widthSizeClass) {
                            WindowWidthSizeClass.Compact -> {
                                navController.navigate("RecipeDetails/${recipe.id}")
                            }
                        }
                    }

                    NavHost(
                        // Set up navigation
                        navController = navController,
                        startDestination = "RecipeList",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        // Recipe list screen
                        composable(route = "RecipeList") {
                            RecipeExplorerApp(
                                windowSize,
                                viewModel,
                                seeDetails
                            )
                        }

                        // Recipe details screen
                        composable(
                            route = "RecipeDetails/{recipeId}",
                            arguments = listOf(
                                navArgument("recipeId") {
                                    type = NavType.IntType
                                }
                            )
                        ) {
                            RecipeDetailScreen(
                                modifier = Modifier, viewModel
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecipePreview() {
    RecipeExplorerTheme {
        
    }
}