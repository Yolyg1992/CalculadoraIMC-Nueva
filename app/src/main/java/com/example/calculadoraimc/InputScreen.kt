package com.example.calculadoraimc

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun InputScreen(
    onNavigateToResult: (nombre: String, imc: Double) -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var mensajeError by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
    ) {
        Text(
            text = "Calculadora IMC",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre completo") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = nombre.isBlank() && mensajeError != null
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = peso,
            onValueChange = { peso = it },
            label = { Text("Peso (kg)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = mensajeError != null
        )

        Spacer(modifier = Modifier.height(16.dp))

         OutlinedTextField(
             value = altura,
             onValueChange = { altura = it },
             label = { Text("Altura (cm)") },
             modifier = Modifier.fillMaxWidth(),
             singleLine = true,
             isError = mensajeError != null
         )

        if (mensajeError != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = mensajeError!!,
                color = Color.Red,
                fontSize = 14.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                val pesoValido = peso.toDoubleOrNull()
                val alturaValida = altura.toDoubleOrNull()

                android.util.Log.d("IMC_DEBUG", "Botón presionado - Nombre: '$nombre', Peso: '$peso', Altura: '$altura'")
                android.util.Log.d("IMC_DEBUG", "Valores parseados - Peso: $pesoValido, Altura: $alturaValida")

                if (nombre.isBlank()) {
                    mensajeError = "Por favor, ingresa tu nombre"
                    android.util.Log.d("IMC_DEBUG", "Error: Nombre en blanco")
                } else if (pesoValido == null || pesoValido <= 0) {
                    mensajeError = "Por favor, ingresa un peso valido mayor a 0 kg"
                    android.util.Log.d("IMC_DEBUG", "Error: Peso inválido")
                } else if (alturaValida == null || alturaValida <= 0) {
                    mensajeError = "Por favor, ingresa una altura válida mayor a 0 cm"
                    android.util.Log.d("IMC_DEBUG", "Error: Altura inválida")
                } else {
                    mensajeError = null
                    // Convertir altura de centímetros a metros
                    val alturaEnMetros = alturaValida / 100.0
                    val imcCalculado = pesoValido / (alturaEnMetros * alturaEnMetros)

                    android.util.Log.d("IMC_DEBUG", "✅ VALIDACIÓN OK - IMC: $imcCalculado")
                    android.util.Log.d("IMC_DEBUG", "Navegando a: resultado/$nombre/$imcCalculado")

                    onNavigateToResult(nombre, imcCalculado)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular IMC", fontSize = 18.sp)
        }
    }
}