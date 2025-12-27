package rmc.frontend.presentation.user.account

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import org.koin.androidx.compose.koinViewModel
import rmc.frontend.plugins.navigation.Screen
import rmc.frontend.presentation.framework.components.RmcScreen

@Composable
fun AccountScreen(backStack: NavBackStack<NavKey>) {
    val viewModel: AccountViewModel = koinViewModel()
    val state = viewModel.uiState

    viewModel.onLogoutSuccess = { backStack.add(Screen.Homepage) }

    RmcScreen(backStack = backStack) {
        Spacer(Modifier.height(24.dp))

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .background(Color(0xFF2C2C2C), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(48.dp)
                )
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = "${state.firstName} ${state.lastName}".trim().ifEmpty { "Loading..." },
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(text = state.email, color = Color.Gray, fontSize = 14.sp)
        }

        Spacer(Modifier.height(32.dp))

        val menuItems = listOf(
            Icons.Default.Edit to "Add address" to { backStack.add(Screen.Address) },
            Icons.Default.RecordVoiceOver to "Request Renter Roll" to { /* RENTEROLL */ },
            Icons.Default.DirectionsCar to "My cars" to { /* CARS */ },
            Icons.Default.Favorite to "Favorites" to {},
            Icons.Default.Settings to "Settings" to {},
            Icons.Default.Help to "Help & support" to {}
        )

        menuItems.forEach { (item, onClick) ->
            val (icon, title) = item
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
                    .background(Color(0xFF2C2C2C), RoundedCornerShape(14.dp))
                    .clickable { onClick() }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = Color.White)
                Spacer(Modifier.width(16.dp))
                Text(title, color = Color.White, fontSize = 15.sp)
            }
        }

        Spacer(Modifier.weight(1f))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .background(Color(0xFF2C2C2C), RoundedCornerShape(14.dp))
                .clickable { viewModel.logout() }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Logout, contentDescription = null, tint = Color.Red)
            Spacer(Modifier.width(16.dp))
            Text("Log out", color = Color.Red, fontSize = 15.sp)
        }

        state.error?.let {
            Spacer(Modifier.height(16.dp))
            Text(it, color = Color.Red)
        }

        Spacer(Modifier.height(16.dp))
    }
}
