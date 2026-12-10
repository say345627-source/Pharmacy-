package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.PharmaRepository
import com.example.ui.screens.DetailScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.theme.PharmacyReferenceTheme
import com.example.viewmodel.PharmaViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PharmacyReferenceTheme {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    val navController = rememberNavController()
                    val viewModel: PharmaViewModel = viewModel()
                    val masteredIds by viewModel.masteredIds.collectAsState()

                    NavHost(navController = navController, startDestination = "home") {
                        composable("home") {
                            HomeScreen(
                                viewModel = viewModel,
                                onItemClick = { id ->
                                    navController.navigate("detail/$id")
                                }
                            )
                        }
                        composable(
                            route = "detail/{ingredientId}",
                            arguments = listOf(navArgument("ingredientId") { type = NavType.IntType })
                        ) { backStackEntry ->
                            val ingredientId = backStackEntry.arguments?.getInt("ingredientId") ?: 1
                            val ingredient = PharmaRepository.ingredients.find { it.id == ingredientId }
                                ?: PharmaRepository.ingredients.first()
                            val isMastered = masteredIds.contains(ingredient.id)

                            DetailScreen(
                                ingredient = ingredient,
                                isMastered = isMastered,
                                onBack = { navController.popBackStack() },
                                onToggleMastered = { viewModel.toggleMastered(ingredient.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}
