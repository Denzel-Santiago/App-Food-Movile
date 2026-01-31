package com.Proyecto.app_de_servicio.features.foodplanner.presentation.screens

import MealCard
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.Proyecto.app_de_servicio.features.foodplanner.presentation.viewmodel.MealViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: MealViewModel
) {

    val meals by viewModel.meals.collectAsState()

    val backgroundGradient = Brush.verticalGradient(
        listOf(
            Color(0xFF1A0826),
            Color(0xFF2A0E3F),
            Color(0xFF3B145F)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient)
    ) {

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(
                top = 24.dp,
                bottom = 24.dp
            )
        ) {

            items(meals) { meal ->
                MealCard(
                    meal = meal,
                    onClick = {
                        navController.navigate("detail/${meal.idMeal}")
                    }
                )
            }
        }
    }
}
