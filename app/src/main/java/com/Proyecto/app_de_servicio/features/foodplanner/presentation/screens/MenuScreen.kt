import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.Proyecto.app_de_servicio.features.foodplanner.presentation.components.GamerCard

@Composable
fun MenuScreen(navController: NavController) {

    val backgroundGradient = Brush.verticalGradient(
        listOf(
            Color(0xFF1A0826), // morado casi negro
            Color(0xFF3B145F)  // morado profundo
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundGradient)
            .padding(20.dp),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Food Planner",
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White
        )

        GamerCard(
            title = "🍲 Platillos",
            gradient = listOf(Color(0xFF7B1FA2), Color(0xFF9C27B0)),
            onClick = { navController.navigate("home") }
        )

        GamerCard(
            title = "❤️ Favoritos",
            gradient = listOf(Color(0xFF8E24AA), Color(0xFFD500F9)),
            onClick = { navController.navigate("favorites") }
        )

        GamerCard(
            title = "🔍 Buscar",
            gradient = listOf(Color(0xFF6A1B9A), Color(0xFFAB47BC)),
            onClick = { navController.navigate("search") }
        )

        GamerCard(
            title = "ℹ️ Información",
            gradient = listOf(Color(0xFF4A148C), Color(0xFF7E57C2)),
            onClick = { navController.navigate("about") }
        )
    }
}
