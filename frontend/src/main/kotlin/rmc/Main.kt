package rmc

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.window.singleWindowApplication
import rmc.ui.loginScreen

fun main() =
    singleWindowApplication(title = "Login App") {
        app()
    }

@Composable
fun app() {
    Surface(color = MaterialTheme.colorScheme.background) {
        loginScreen { token ->
            println("Succesvolle login! Token: $token")
        }
    }
}
