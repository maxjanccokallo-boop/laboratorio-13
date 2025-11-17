package com.example.animatedvisibilitydemo

import androidx.compose.animation.*
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.animateColorAsState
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
import androidx.compose.ui.text.font.FontWeight

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun FinalAnimationScreen() {

    // Estado del cuadro
    var toggled by remember { mutableStateOf(false) }

    // Animación tamaño
    val sizeAnim by animateDpAsState(
        targetValue = if (toggled) 200.dp else 120.dp,
        animationSpec = tween(800)
    )

    // Animación color
    val colorAnim by animateColorAsState(
        targetValue = if (toggled) Color(0xFF03A9F4) else Color(0xFFFF5722),
        animationSpec = tween(800)
    )

    // Estado botón visible
    var buttonVisible by remember { mutableStateOf(true) }

    // Estado modo claro/oscuro
    var darkMode by remember { mutableStateOf(false) }

    // Fondo dinámico según modo
    val backgroundColor by animateColorAsState(
        targetValue = if (darkMode) Color(0xFF121212) else Color(0xFFFFFFFF),
        animationSpec = tween(600)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            // TITULO con AnimatedContent
            AnimatedContent(
                targetState = darkMode,
                transitionSpec = {
                    fadeIn(tween(500)) with fadeOut(tween(500))
                }
            ) { isDark ->
                Text(
                    text = if (isDark) "🌙 Modo Oscuro Activado" else "☀️ Modo Claro Activado",
                    color = if (isDark) Color.White else Color.Black,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            // CUADRO ANIMADO
            Box(
                modifier = Modifier
                    .size(sizeAnim)
                    .background(colorAnim, RoundedCornerShape(16.dp))
                    .padding(16.dp)
            )

            Spacer(modifier = Modifier.height(30.dp))

            Button(onClick = { toggled = !toggled }) {
                Text("Cambiar Tamaño y Color")
            }

            Spacer(modifier = Modifier.height(20.dp))

            AnimatedVisibility(
                visible = buttonVisible,
                enter = slideInVertically(tween(700)) + fadeIn(tween(700)),
                exit = slideOutVertically(tween(700)) + fadeOut(tween(700))
            ) {
                Button(onClick = { buttonVisible = false }) {
                    Text("Ocultar este botón")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(onClick = { darkMode = !darkMode }) {
                Text("Alternar Modo Claro / Oscuro")
            }
        }
    }
}
