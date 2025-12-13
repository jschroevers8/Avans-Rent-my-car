package rmc.frontend.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import rmc.frontend.presentation.account.AccountScreen
import rmc.frontend.presentation.cars.CarsScreen
import rmc.frontend.presentation.createadvertisement.CreateAdvertisementScreen
import rmc.frontend.presentation.createcar.CreateCarScreen
import rmc.frontend.presentation.createdashboard.CreateDashboardScreen
import rmc.frontend.presentation.homepage.HomePageScreen
import rmc.frontend.presentation.login.LoginScreen
import rmc.frontend.presentation.notification.NotificationScreen
import rmc.frontend.presentation.signup.SignupScreen

@Composable
fun AppNavigator() {
    val backStack = rememberNavBackStack(Screen.Homepage)

    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() },
        entryProvider = { screen ->
            NavEntry(screen) {
                when (screen) {
                    is Screen.Login -> LoginScreen(backStack)
                    is Screen.Signup -> SignupScreen(backStack)
                    is Screen.CreateCar -> CreateCarScreen(
                        backStack = backStack,
                        onCarCreated = {
                            backStack.removeLastOrNull()
                            backStack.add(Screen.Homepage)
                        }
                    )
                    is Screen.Homepage -> HomePageScreen(backStack)
                    is Screen.Cars -> CarsScreen(backStack)
                    is Screen.Notification -> NotificationScreen(backStack)
                    is Screen.Account -> AccountScreen(backStack)
                    is Screen.CreateDashboard -> CreateDashboardScreen(backStack)
                    is Screen.Advertisement -> CreateAdvertisementScreen(
                        backStack = backStack,
                        onAdvertisementCreated = {
                            backStack.removeLastOrNull()
                            backStack.add(Screen.Homepage)
                        }
                    )




                }
            }
        }
    )
}

