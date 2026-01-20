package rmc.frontend.plugins.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import rmc.frontend.data.local.AuthManager
import rmc.frontend.presentation.admin.renterrequests.AdminRenterRequestsScreen
import rmc.frontend.presentation.user.account.AccountScreen
import rmc.frontend.presentation.advertisement.overview.AvailableAdvertisementsScreen
import rmc.frontend.presentation.advertisement.create.CreateAdvertisementScreen
import rmc.frontend.presentation.car.create.CreateCarScreen
import rmc.frontend.presentation.car.recommended.RecommendedCarScreen
import rmc.frontend.presentation.dashboard.create.CreateDashboardScreen
import rmc.frontend.presentation.advertisement.overview.homepage.HomePageScreen
import rmc.frontend.presentation.user.notification.NotificationScreen
import rmc.frontend.presentation.user.login.LoginScreen
import rmc.frontend.presentation.advertisement.overview.show.ShowAdvertisementScreen
import rmc.frontend.presentation.rental.create.CreateReservationScreen
import rmc.frontend.presentation.rental.myrentals.MyRentalsScreen
import rmc.frontend.presentation.car.personal.edit.EditPersonalCarScreen
import rmc.frontend.presentation.car.personal.PersonalCarsScreen
import rmc.frontend.presentation.user.address.AddressScreen
import rmc.frontend.presentation.user.signup.SignupScreen

@Composable
fun AppNavigator() {
    val context = LocalContext.current
    val authManager = remember { AuthManager(context) }
    val backStack = rememberNavBackStack(Screen.Homepage)

    val token by authManager.authTokenFlow.collectAsState(initial = null)

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },
        entryProvider = entryProvider@{ navKey ->
            val screen = navKey as? Screen
                ?: return@entryProvider NavEntry(navKey) { }
            NavEntry(screen) {

                if (screen.requiresAuth && token == null) {
                    LaunchedEffect(screen) {
                        backStack.add(Screen.Login(screen))
                    }

                    return@NavEntry
                }

                when (screen) {
                    is Screen.Login -> LoginScreen(backStack,screen.targetScreen)
                    is Screen.Signup -> SignupScreen(backStack, screen.targetScreen)
                    is Screen.Homepage -> HomePageScreen(backStack)
                    is Screen.AvailableAdvertisements -> AvailableAdvertisementsScreen(backStack)
                    is Screen.ShowAdvertisement -> ShowAdvertisementScreen(backStack, screen.advertisementId)
                    is Screen.CreateCar -> CreateCarScreen(backStack)
                    is Screen.PersonalCars -> PersonalCarsScreen(backStack)
                    is Screen.Account -> AccountScreen(backStack)
                    is Screen.Address -> AddressScreen(backStack)
                    is Screen.Notification -> NotificationScreen(backStack)
                    is Screen.CreateDashboard -> CreateDashboardScreen(backStack)
                    is Screen.Advertisement -> CreateAdvertisementScreen(backStack)
                    is Screen.EditPersonalCar -> EditPersonalCarScreen(backStack, screen.carId)
                    is Screen.AdminRenterRequests -> AdminRenterRequestsScreen(backStack)
                    is Screen.CreateReservation -> CreateReservationScreen(backStack, screen.advertisementId)
                    is Screen.MyRentals -> MyRentalsScreen(backStack)
                    is Screen.RecommendedCar -> RecommendedCarScreen(backStack)
                }
            }
        }
    )
}
