package com.Proyecto.app_de_servicio.features.foodplanner.presentation.screens.favorites

import MealCard
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.Proyecto.app_de_servicio.features.foodplanner.presentation.viewmodel.MealViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    navController: NavController,
    viewModel: MealViewModel
) {
    val favorites by viewModel.favorites.collectAsState()

    Scaffold(
        containerColor = Color(0xFF12001A),
        topBar = {
            TopAppBar(
                title = { Text("❤️ Favoritos") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1E0033),
                    titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF12001A))
                .padding(paddingValues)
        ) {

            if (favorites.isEmpty()) {

                // 🌙 Estado vacío elegante
                Card(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFF2A0E3F)
                    ),
                    elevation = CardDefaults.cardElevation(10.dp),
                    shape = MaterialTheme.shapes.large
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "Aún no hay favoritos",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Marca platillos con ❤️ para verlos aquí",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFD1B3FF)
                        )
                    }
                }

            } else {

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(favorites) { meal ->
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
    }
}
