package rmc.frontend.presentation.framework

import rmc.frontend.plugins.navigation.Screen
import androidx.compose.runtime.Composable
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

@Composable
fun BottomNavigationBar(
    backStack: NavBackStack<NavKey>,
    onItemSelected: (Screen) -> Unit
) {
    val items = listOf(
        Screen.Homepage to Icons.Default.Home,
        Screen.AvailableAdvertisements to Icons.Default.DirectionsCar,
        Screen.CreateDashboard to Icons.Default.AddCircle,
        Screen.Notification to Icons.Default.Notifications,
        Screen.Account to Icons.Default.AccountCircle,
        )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(75.dp)
            .background(Color(0xFF2C2C2C)),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        val currentScreen = backStack.lastOrNull() ?: Screen.AvailableAdvertisements

        items.forEach { (screen, icon) ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .clickable { onItemSelected(screen) }
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = screen::class.simpleName,
                    tint = if (currentScreen == screen) Color.White else Color.Gray,
                    modifier = Modifier.size(36.dp)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .height(3.dp)
                        .width(30.dp)
                        .background(if (currentScreen == screen) Color.Red else Color.Transparent)
                )
            }
        }
    }
}
