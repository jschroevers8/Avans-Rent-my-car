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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import org.koin.androidx.compose.koinViewModel
import rmc.frontend.data.remote.user.UserType
import rmc.frontend.plugins.navigation.Screen
import rmc.frontend.presentation.framework.components.ConfirmDialog
import rmc.frontend.presentation.framework.components.RmcScreen
import rmc.frontend.presentation.user.account.components.RequestRenterRollSection

@Composable
fun AccountScreen(backStack: NavBackStack<NavKey>) {
    val viewModel: AccountViewModel = koinViewModel()
    val state = viewModel.uiState

    var showRequestRenterRollDialog by remember { mutableStateOf(false) }
    var showLogoutDialog by remember { mutableStateOf(false) }

    viewModel.onLogoutSuccess = {
        backStack.add(Screen.Homepage)
    }

    LaunchedEffect(Unit) {
        viewModel.loadUser()
    }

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
                text = "${state.firstName} ${state.lastName}"
                    .trim()
                    .ifEmpty { "Loading..." },
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = state.email,
                color = Color.Gray,
                fontSize = 14.sp
            )
        }

        Spacer(Modifier.height(32.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .background(Color(0xFF2C2C2C), RoundedCornerShape(14.dp))
                .clickable { backStack.add(Screen.Address) }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = Icons.Default.Edit, contentDescription = null, tint = Color.White)
            Spacer(Modifier.width(16.dp))
            Text("Add address", color = Color.White, fontSize = 15.sp)
        }

        RequestRenterRollSection(
            state = state,
            showDialog = showRequestRenterRollDialog,
            onShowDialog = { showRequestRenterRollDialog = true },
            onDismissDialog = { showRequestRenterRollDialog = false },
            onConfirm = {
                showRequestRenterRollDialog = false
                viewModel.requestRenterRoll()
            }
        )

        if (state.userType == UserType.ADMIN) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp)
                    .background(Color(0xFF2C2C2C), RoundedCornerShape(14.dp))
                    .clickable {
                        backStack.add(Screen.AdminRenterRequests)
                    }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.AdminPanelSettings,
                    contentDescription = null,
                    tint = Color.White
                )
                Spacer(Modifier.width(16.dp))
                Text(
                    text = "Renter aanvragen",
                    color = Color.White,
                    fontSize = 15.sp
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .background(Color(0xFF2C2C2C), RoundedCornerShape(14.dp))
                .clickable { backStack.add(Screen.PersonalCars) }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = Icons.Default.DirectionsCar, contentDescription = null, tint = Color.White)
            Spacer(Modifier.width(16.dp))
            Text("My cars", color = Color.White, fontSize = 15.sp)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .background(Color(0xFF2C2C2C), RoundedCornerShape(14.dp))
                .clickable { backStack.add(Screen.MyRentals) }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = Icons.Default.Receipt, contentDescription = null, tint = Color.White)
            Spacer(Modifier.width(16.dp))
            Text("My rentals", color = Color.White, fontSize = 15.sp)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .background(Color(0xFF2C2C2C), RoundedCornerShape(14.dp))
                .clickable { }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = Icons.Default.Favorite, contentDescription = null, tint = Color.White)
            Spacer(Modifier.width(16.dp))
            Text("Favorites", color = Color.White, fontSize = 15.sp)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .background(Color(0xFF2C2C2C), RoundedCornerShape(14.dp))
                .clickable { }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = Icons.Default.Settings, contentDescription = null, tint = Color.White)
            Spacer(Modifier.width(16.dp))
            Text("Settings", color = Color.White, fontSize = 15.sp)
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .background(Color(0xFF2C2C2C), RoundedCornerShape(14.dp))
                .clickable { }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = Icons.Default.Help, contentDescription = null, tint = Color.White)
            Spacer(Modifier.width(16.dp))
            Text("Help & support", color = Color.White, fontSize = 15.sp)
        }

        Spacer(Modifier.weight(1f))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
                .background(Color(0xFF2C2C2C), RoundedCornerShape(14.dp))
                .clickable { showLogoutDialog = true }
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Logout, contentDescription = null, tint = Color.Red)
            Spacer(Modifier.width(16.dp))
            Text("Log out", color = Color.Red, fontSize = 15.sp)
        }

        if (showLogoutDialog) {
            ConfirmDialog(
                title = "Uitloggen",
                message = "Weet je zeker dat je wilt uitloggen?",
                onConfirm = {
                    showLogoutDialog = false
                    viewModel.logout()
                },
                onDismiss = { showLogoutDialog = false }
            )
        }

        state.error?.let {
            Spacer(Modifier.height(16.dp))
            Text(it, color = Color.Red)
        }

        Spacer(Modifier.height(16.dp))
    }
}