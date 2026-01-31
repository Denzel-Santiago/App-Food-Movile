package com.Proyecto.app_de_servicio.features.foodplanner.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.Proyecto.app_de_servicio.features.foodplanner.presentation.viewmodel.MealViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    mealId: String,
    viewModel: MealViewModel
) {
    val selectedMeal by viewModel.selectedMeal.collectAsState()
    val favorites by viewModel.favorites.collectAsState()

    LaunchedEffect(mealId) {
        viewModel.selectMeal(mealId)
    }

    if (selectedMeal == null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF12001A)),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = Color(0xFFD1B3FF))
        }
        return
    }

    val meal = selectedMeal!!
    val isFavorite = favorites.any { it.idMeal == meal.idMeal }

    Scaffold(
        containerColor = Color(0xFF12001A), // 🔥 FONDO GLOBAL
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1E0033),
                    titleContentColor = Color.White
                ),
                title = { Text(meal.strMeal) },
                actions = {
                    IconButton(
                        onClick = { viewModel.toggleFavorite(meal) }
                    ) {
                        Icon(
                            imageVector = if (isFavorite)
                                Icons.Filled.Favorite
                            else
                                Icons.Outlined.FavoriteBorder,
                            contentDescription = "Favorito",
                            tint = if (isFavorite)
                                Color(0xFFFF4D6D)
                            else
                                Color(0xFFD1B3FF)
                        )
                    }
                }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF12001A)) // 🔥 asegura el fondo
                .padding(padding)
        ) {

            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
            ) {

                AsyncImage(
                    model = meal.strMealThumb,
                    contentDescription = meal.strMeal,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp),
                    contentScale = ContentScale.Crop
                )

                Card(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF2A0E3F)
                    ),
                    elevation = CardDefaults.cardElevation(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            text = meal.strMeal,
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Categoría: ${meal.strCategory ?: "Sin categoría"}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFD1B3FF)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Instrucciones",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = meal.strInstructions ?: "Sin instrucciones disponibles",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color(0xFFE6D9FF)
                        )
                    }
                }
            }
        }
    }
}


private fun translateCategory(category: String?): String {
    if (category == null) return "Sin categoría"
    return when (category) {
        "Vegetarian" -> "Vegetariano"
        "Beef" -> "Carne de res"
        "Chicken" -> "Pollo"
        "Dessert" -> "Postre"
        "Pasta" -> "Pasta"
        "Seafood" -> "Mariscos"
        "Side" -> "Acompañamiento"
        "Starter" -> "Entrada"
        "Vegan" -> "Vegano"
        "Breakfast" -> "Desayuno"
        "Goat" -> "Cabra"
        "Lamb" -> "Cordero"
        "Miscellaneous" -> "Misceláneo"
        "Pork" -> "Cerdo"
        else -> category
    }
}
