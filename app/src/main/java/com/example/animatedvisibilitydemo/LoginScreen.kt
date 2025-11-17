package com.example.animatedvisibilitydemo

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun LoginScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(text = "Bienvenido", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = { navController.navigate("animated") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(" (AnimatedVisibility)")
        }

        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = { navController.navigate("colorAnimation") },  // ✅ Nuevo botón
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("(Cambio de Color)")
        }

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedButton(
            onClick = { /* Aquí en el futuro pantalla Registrar */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Crear Cuenta")
        }

        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = { navController.navigate("sizeAndPosition") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("(Tamaño y Posición)")
        }
        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = { navController.navigate("animatedContent") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(" (AnimatedContent)")
        }
        Spacer(modifier = Modifier.height(15.dp))

        Button(
            onClick = { navController.navigate("finalExercise") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("(Animaciones Combinadas)")
        }

    }
}
