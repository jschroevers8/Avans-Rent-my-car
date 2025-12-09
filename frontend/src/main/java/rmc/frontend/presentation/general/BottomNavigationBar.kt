package rmc.frontend.presentation.general

import Screen
import androidx.compose.runtime.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey

// Simulatie van lokale opslag van auth key
object LocalAuthStorage {
    private var authKey: String? = null

    fun getAuthKey(): String? = authKey
    fun saveAuthKey(key: String) {
        authKey = key
    }
    fun clearAuthKey() {
        authKey = null
    }
}

fun isUserAuthenticated(): Boolean {
    return !LocalAuthStorage.getAuthKey().isNullOrEmpty()
}

@Composable
fun BottomNavigationBar(
    backStack: NavBackStack<NavKey>,
    onItemSelected: (Screen) -> Unit
) {
    val items = listOf(
        Screen.Cars to Icons.Default.Home,
        Screen.CreateCar to Icons.Default.AddCircle,
    )

    var pendingScreen by remember { mutableStateOf<Screen?>(null) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF2C2C2C)),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        val currentScreen = backStack.lastOrNull() ?: Screen.Cars

        items.forEach { (screen, icon) ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .clickable {
                        if (screen == Screen.CreateCar && !isUserAuthenticated()) {
                            // gebruiker is niet ingelogd, stuur naar login
                            pendingScreen = screen
                            onItemSelected(Screen.Login)
                        } else {
                            onItemSelected(screen)
                        }
                    }
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = screen::class.simpleName,
                    tint = if (currentScreen == screen) Color.White else Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .height(2.dp)
                        .width(24.dp)
                        .background(if (currentScreen == screen) Color.Red else Color.Transparent)
                )
            }
        }
    }

    // Deze effect kan worden gebruikt na succesvolle login
    LaunchedEffect(pendingScreen) {
        if (pendingScreen == Screen.Cars && pendingScreen != null && isUserAuthenticated()) {
            onItemSelected(pendingScreen!!)
            pendingScreen = null
        }
    }
}