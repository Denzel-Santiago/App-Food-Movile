package com.Proyecto.app_de_servicio.features.foodplanner.presentation.navigation

import MenuScreen
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.Proyecto.app_de_servicio.features.foodplanner.presentation.screens.DetailScreen
import com.Proyecto.app_de_servicio.features.foodplanner.presentation.screens.HomeScreen
import com.Proyecto.app_de_servicio.features.foodplanner.presentation.screens.about.AboutScreen
import com.Proyecto.app_de_servicio.features.foodplanner.presentation.screens.favorites.FavoritesScreen
import com.Proyecto.app_de_servicio.features.foodplanner.presentation.screens.search.SearchScreen
import com.Proyecto.app_de_servicio.features.foodplanner.presentation.viewmodel.MealViewModel

@Composable
fun FoodPlannerNav() {

    val navController = rememberNavController()
    val viewModel: MealViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "menu"
    ) {

        composable("menu") {
            MenuScreen(navController)
        }

        composable("home") {
            HomeScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable("detail/{mealId}") { backStackEntry ->
            val mealId = backStackEntry.arguments?.getString("mealId") ?: ""

            DetailScreen(
                mealId = mealId,
                viewModel = viewModel
            )
        }

        composable("favorites") {
            FavoritesScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable("search") {
            SearchScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable("about") {
            AboutScreen()
        }
    }
}
