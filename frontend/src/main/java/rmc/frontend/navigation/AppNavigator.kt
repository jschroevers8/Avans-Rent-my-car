package rmc.frontend.navigation

import Screen
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import rmc.frontend.presentation.createcar.CreateCarScreen
import rmc.frontend.presentation.general.LocalAuthStorage
import rmc.frontend.presentation.homepage.HomePageScreen
import rmc.frontend.presentation.login.LoginScreen
import rmc.frontend.presentation.signup.SignupScreen

@Composable
fun AppNavigator() {
    val backStack = rememberNavBackStack(Screen.Cars)

    var pendingScreen by remember { mutableStateOf<Screen?>(null) }

    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() },
        entryProvider = { screen ->
            NavEntry(screen) {
                when (screen) {
                    is Screen.Login -> LoginScreen(
                        backStack = backStack,
                        onLoginSuccess = { authKey ->
                            pendingScreen?.let {
                                backStack.add(it)
                                pendingScreen = null
                            } ?: run {
                                backStack.add(Screen.Cars)
                            }
                        }
                    )
                    is Screen.Signup -> SignupScreen(backStack)
                    is Screen.CreateCar -> {
                        if (LocalAuthStorage.getAuthKey().isNullOrEmpty()) {
                            pendingScreen = Screen.CreateCar
                            backStack.add(Screen.Login)
                        } else {
                            CreateCarScreen(
                                backStack = backStack,
                                onCarCreated = {
                                    backStack.removeLastOrNull()
                                    backStack.add(Screen.Cars)
                                }
                            )
                        }
                    }
                    is Screen.Cars -> HomePageScreen(backStack)
                }
            }
        }
    )
}
