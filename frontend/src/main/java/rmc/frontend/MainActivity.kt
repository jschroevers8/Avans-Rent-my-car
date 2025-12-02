package rmc.frontend

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import rmc.frontend.presentation.createcar.CreateCarScreen
import rmc.frontend.presentation.homepage.CarsScreen
import rmc.frontend.presentation.login.LoginScreen
import rmc.frontend.presentation.signup.SignupScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()

            Surface(color = MaterialTheme.colorScheme.background) {
                NavHost(
                    navController = navController,
                    startDestination = "cars_screen" // Startscherm
                ) {
                    composable("login_screen") {
                        LoginScreen(navController = navController)
                    }
                    composable("signup_screen") {
                        SignupScreen(navController = navController)
                    }
                    composable("create_car") {
                        CreateCarScreen(
                            onCarCreated = {
                                // Na het aanmaken van een auto naar CarsScreen navigeren
                                navController.navigate("cars_screen") {
                                    popUpTo("create_car") { inclusive = true }
                                }
                            }
                        )
                    }
                    composable("cars_screen") {
                        CarsScreen()
                    }
                }
            }
        }
    }
}
