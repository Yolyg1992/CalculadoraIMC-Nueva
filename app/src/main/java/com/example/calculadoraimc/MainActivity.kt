package com.example.calculadoraimc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.calculadoraimc.ui.theme.CalculadoraIMCTheme
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraIMCTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { _ ->
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "input"
    ) {
        composable("input") {
            InputScreen(
                onNavigateToResult = { nombre, imc ->
                    android.util.Log.d("IMC_DEBUG", "onNavigateToResult llamado - Nombre: $nombre, IMC: $imc")
                    val imcFormateado = String.format(Locale.US, "%.2f", imc)
                    android.util.Log.d("IMC_DEBUG", "IMC Formateado: $imcFormateado")
                    android.util.Log.d("IMC_DEBUG", "Navegando a: resultado/$nombre/$imcFormateado")
                    navController.navigate("resultado/$nombre/$imcFormateado")
                    android.util.Log.d("IMC_DEBUG", "✅ Navegación completada")
                }
            )
        }

        composable(
            route = "resultado/{nombre}/{imc}",
            arguments = listOf(
                navArgument("nombre") { type = NavType.StringType },
                navArgument("imc") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
            val imc = backStackEntry.arguments?.getString("imc")?.toDoubleOrNull() ?: 0.0

            ResultScreen(
                nombre = nombre,
                imc = imc,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CalculadoraIMCTheme {
        Text("IMC Calculator")
    }
}