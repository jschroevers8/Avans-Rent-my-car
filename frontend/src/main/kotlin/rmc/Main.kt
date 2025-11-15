package rmc

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.window.singleWindowApplication
import rmc.ui.LoginScreen

fun main() = singleWindowApplication(title = "Login App") {
    App()
}

@Composable
fun App() {
    Surface(color = MaterialTheme.colorScheme.background) {
        LoginScreen { token ->
            println("Succesvolle login! Token: $token")
        }
    }
}
