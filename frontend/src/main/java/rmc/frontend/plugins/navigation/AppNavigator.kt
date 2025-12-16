package rmc.frontend.plugins.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import rmc.frontend.data.local.AuthManager
import rmc.frontend.data.remote.KtorApi
import rmc.frontend.presentation.auth.AuthenticatedScreen
import rmc.frontend.presentation.account.AccountScreen
import rmc.frontend.presentation.cars.CarsScreen
import rmc.frontend.presentation.cars.CarsViewModel
import rmc.frontend.presentation.cars.CarsViewModelFactory
import rmc.frontend.presentation.createadvertisement.CreateAdvertisementScreen
import rmc.frontend.presentation.createcar.CreateCarScreen
import rmc.frontend.presentation.createcar.CreateCarViewModel
import rmc.frontend.presentation.createcar.CreateCarViewModelFactory
import rmc.frontend.presentation.createdashboard.CreateDashboardScreen
import rmc.frontend.presentation.homepage.HomePageScreen
import rmc.frontend.presentation.homepage.HomepageViewModel
import rmc.frontend.presentation.homepage.HomepageViewModelFactory
import rmc.frontend.presentation.user.login.LoginScreen
import rmc.frontend.presentation.notification.NotificationScreen
import rmc.frontend.presentation.singlecar.SingleCarScreen
import rmc.frontend.presentation.user.signup.SignupScreen
import rmc.frontend.repositories.AdvertisementRepository
import rmc.frontend.repositories.CarRepository
import rmc.frontend.repositories.UserRepository

@Composable
fun AppNavigator() {
    val context = LocalContext.current
    val authManager = remember { AuthManager(context) }

    val ktorApi = KtorApi(authManager = authManager)

    val advertisementRepository = AdvertisementRepository(ktorApi)
    val userRepository = UserRepository(ktorApi)
    val carRepository = CarRepository(ktorApi)

    val backStack = rememberNavBackStack(Screen.Homepage)

    NavDisplay(
        backStack = backStack,
        onBack = { if (backStack.size > 1) backStack.removeLastOrNull() },
        entryProvider = { screen ->
            NavEntry(screen) {
                when (screen) {
                    is Screen.Login -> {
                        LoginScreen(backStack, Screen.Cars)
                    }

                    is Screen.Signup -> {
                        SignupScreen(backStack)
                    }

                    is Screen.CreateCar -> {
                        val createCarViewModel: CreateCarViewModel = viewModel(
                            factory = CreateCarViewModelFactory(carRepository)
                        )
                        AuthenticatedScreen(
                            authManager = authManager,
                            backStack = backStack,
                            targetScreen = Screen.CreateCar
                        ) {
                            CreateCarScreen(
                                backStack = backStack,
                                onCarCreated = {
                                    backStack.removeLastOrNull()
                                    backStack.add(Screen.Cars)
                                },
                                viewModel = createCarViewModel,
                            )
                        }
                    }
                    is Screen.Homepage -> {
                        val viewModel: HomepageViewModel = viewModel(
                            factory = HomepageViewModelFactory(advertisementRepository)
                        )
                        HomePageScreen(backStack, viewModel)
                    }
                    is Screen.SingleCar -> SingleCarScreen(backStack, screen.carId)
                    is Screen.Cars -> {
                        val viewModel: CarsViewModel = viewModel(
                            factory = CarsViewModelFactory(advertisementRepository)
                        )
                        CarsScreen(backStack, viewModel)
                    }
                    is Screen.Notification -> NotificationScreen(backStack)
                    is Screen.Account -> AccountScreen(backStack, authManager)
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

