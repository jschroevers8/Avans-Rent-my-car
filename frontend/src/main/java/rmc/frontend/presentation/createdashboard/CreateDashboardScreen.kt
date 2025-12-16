package rmc.frontend.presentation.createdashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import rmc.frontend.presentation.general.BottomNavigationBar

@Composable
fun CreateDashboardScreen(backStack: NavBackStack<NavKey>) {
    Scaffold(
        bottomBar = {
            BottomNavigationBar(backStack = backStack) { screen ->
                backStack.add(screen)
            }
        },
        containerColor = Color(0xFF1F1F1F)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "What do you want to create?",
                color = Color.White,
                fontSize = 24.sp
            )

            Spacer(Modifier.height(40.dp))

            Button(
                onClick = { backStack.add(Screen.CreateCar) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2C2C2C))
            ) {
                Text("Create a Car", color = Color.White, fontSize = 18.sp)
            }

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = { backStack.add(Screen.Advertisement) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2C2C2C))
            ) {
                Text("Create a Advertisement", color = Color.White, fontSize = 18.sp)
            }
        }
    }
}
