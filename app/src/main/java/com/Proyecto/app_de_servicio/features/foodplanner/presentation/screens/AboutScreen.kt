package com.Proyecto.app_de_servicio.features.foodplanner.presentation.screens.about

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen() {

    Scaffold(
        containerColor = Color(0xFF12001A),
        topBar = {
            TopAppBar(
                title = { Text("ℹ️ Acerca de") },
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
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.extraLarge,
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFF2A0E3F)
                ),
                elevation = CardDefaults.cardElevation(12.dp)
            ) {

                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = null,
                        tint = Color(0xFFB388FF),
                        modifier = Modifier.size(56.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Food Planner",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Planifica, descubre y guarda tus platillos favoritos de forma sencilla.",
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        color = Color(0xFFD1B3FF)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Divider(
                        color = Color(0xFF7C3AED),
                        thickness = 1.dp,
                        modifier = Modifier.padding(horizontal = 32.dp)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Tecnologías",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color(0xFFB388FF)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "• Kotlin\n• Jetpack Compose\n• MVVM\n• Coroutines & Flow\n• Material 3",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "Versión 1.0.0",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFFB39DDB)
                    )
                }
            }
        }
    }
}
