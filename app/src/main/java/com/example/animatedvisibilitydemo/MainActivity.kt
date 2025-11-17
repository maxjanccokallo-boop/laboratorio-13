package com.example.animatedvisibilitydemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {

                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "splash"
                ) {
                    composable("splash") { SplashScreen(navController) }
                    composable("login") { LoginScreen(navController) }
                    composable("animated") { AnimatedVisibilityScreen() }
                    composable("colorAnimation") { ColorAnimationScreen(navController) }
                    composable("sizeAndPosition") { SizeAndPositionScreen() }
                    composable("animatedContent") { AnimatedContentScreen() }
                    composable("finalExercise") { FinalAnimationScreen() }


                }
            }
        }
    }
}
