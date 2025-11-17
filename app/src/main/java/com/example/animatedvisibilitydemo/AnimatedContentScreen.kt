package com.example.animatedvisibilitydemo

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.with
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

enum class EstadoUI { CARGANDO, CONTENIDO, ERROR }

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AnimatedContentScreen() {

    var estado by remember { mutableStateOf(EstadoUI.CARGANDO) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Cambio de Contenido Animado",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF3F3F3)),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(40.dp),
                contentAlignment = Alignment.Center
            ) {

                AnimatedContent(
                    targetState = estado,
                    transitionSpec = {
                        fadeIn(animationSpec = tween(600)) with
                                fadeOut(animationSpec = tween(600))
                    }
                ) { currentState ->
                    when (currentState) {
                        EstadoUI.CARGANDO -> Text("⏳ Cargando...", fontWeight = FontWeight.Bold)
                        EstadoUI.CONTENIDO -> Text("✅ Contenido cargado correctamente", fontWeight = FontWeight.Bold)
                        EstadoUI.ERROR -> Text("❌ Ocurrió un error", fontWeight = FontWeight.Bold, color = Color.Red)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Button(onClick = { estado = EstadoUI.CARGANDO }) { Text("Cargando") }
            Button(onClick = { estado = EstadoUI.CONTENIDO }) { Text("Contenido") }
            Button(onClick = { estado = EstadoUI.ERROR }) { Text("Error") }
        }
    }
}
