package rmc.frontend.presentation.general.createdashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import rmc.frontend.plugins.navigation.Screen
import rmc.frontend.presentation.framework.components.RmcPrimaryText
import rmc.frontend.presentation.framework.components.RmcScreen
import rmc.frontend.presentation.framework.components.RmcSecondaryButton

@Composable
fun CreateDashboardScreen(backStack: NavBackStack<NavKey>) {
    RmcScreen(backStack = backStack, verticalArrangement = Arrangement.Center) {
        RmcPrimaryText(
            "What do you want to create?",
            fontSize = 24,
        )

        Spacer(Modifier.height(40.dp))

        RmcSecondaryButton("Create a Car") { backStack.add(Screen.CreateCar) }

        Spacer(Modifier.height(16.dp))

        RmcSecondaryButton("Create a Advertisement") { backStack.add(Screen.Advertisement) }
    }
}
