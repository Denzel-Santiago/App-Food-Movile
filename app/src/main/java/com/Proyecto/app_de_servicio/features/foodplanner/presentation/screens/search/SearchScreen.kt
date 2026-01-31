package com.Proyecto.app_de_servicio.features.foodplanner.presentation.screens.search

import MealCard
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.Proyecto.app_de_servicio.features.foodplanner.presentation.viewmodel.MealViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    navController: NavController,
    viewModel: MealViewModel
) {

    var query by remember { mutableStateOf("") }
    val meals by viewModel.meals.collectAsState()

    Scaffold(
        containerColor = Color(0xFF12001A),
        topBar = {
            TopAppBar(
                title = { Text("🔍 Buscar platillos") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1E0033),
                )
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF12001A))
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            // 🔎 Campo de búsqueda
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Nombre del platillo") },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFB388FF),
                    unfocusedBorderColor = Color(0xFF6A1B9A),
                    focusedLabelColor = Color(0xFFB388FF),
                    unfocusedLabelColor = Color(0xFFD1B3FF),
                    cursorColor = Color(0xFFB388FF),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 🔘 Botón buscar
            Button(
                onClick = { viewModel.searchMeals(query) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7C3AED)
                )
            ) {
                Text("Buscar")
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 📭 Estado vacío
            if (meals.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Escribe algo y presiona buscar 🍽️",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFD1B3FF)
                    )
                }
            } else {

                // 📋 Resultados
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(16.dp)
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
    }
}
