package com.example.animatedvisibilitydemo

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun SizeAndPositionScreen() {

    // Estado para alternar tamaño y posición
    var moved by remember { mutableStateOf(false) }

    // Animación del tamaño
    val boxSize by animateDpAsState(
        targetValue = if (moved) 180.dp else 100.dp,
        animationSpec = tween(800)
    )

    // Animación del desplazamiento
    val offsetValue by animateDpAsState(
        targetValue = if (moved) 120.dp else 0.dp,
        animationSpec = tween(800)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Animación de Tamaño y Posición",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(20.dp))

        // CUADRO ANIMADO
        Box(
            modifier = Modifier
                .offset(x = offsetValue, y = offsetValue) // movimiento diagonal
                .size(boxSize)                            // tamaño animado
                .background(Color(0xFF9C27B0), RoundedCornerShape(16.dp))
        )

        Spacer(modifier = Modifier.height(40.dp))

        // BOTÓN
        Button(onClick = { moved = !moved }, modifier = Modifier.fillMaxWidth()) {
            Text("Mover y Cambiar Tamaño")
        }
    }
}
