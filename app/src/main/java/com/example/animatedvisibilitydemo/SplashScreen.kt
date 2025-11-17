package com.example.animatedvisibilitydemo

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController) {

    var scale by remember { mutableStateOf(0f) }

    LaunchedEffect(Unit) {
        repeat(20) {
            scale += 0.05f
            delay(30)
        }
        delay(1000)
        navController.navigate("login")
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF4CAF50)),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Animated App",
            fontSize = (40 * scale).sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}
