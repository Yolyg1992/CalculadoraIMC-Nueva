package com.example.calculadoraimc

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

@Composable
fun ResultScreen(
    nombre: String,
    imc: Double,
    onNavigateBack: () -> Unit
) {
    android.util.Log.d("IMC_DEBUG", "=== RESULT SCREEN INITIALIZED ===")
    android.util.Log.d("IMC_DEBUG", "Nombre recibido: '$nombre'")
    android.util.Log.d("IMC_DEBUG", "IMC recibido: $imc")

    val (categoria, color) = when {
        imc < 18.5 -> "Bajo peso" to Color(0xFFFF9800)
        imc < 25.0 -> "Peso normal" to Color(0xFF4CAF50)
        imc < 30.0 -> "Sobrepeso" to Color(0xFFFFC107)
        else -> "Obesidad" to Color(0xFFF44336)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
    ) {
        Text(
            text = "Hola $nombre, tu resultado es:",
            fontSize = 22.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = String.format(Locale.US, "%.1f", imc),
            fontSize = 56.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = categoria,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onNavigateBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver", fontSize = 18.sp)
        }
    }
}