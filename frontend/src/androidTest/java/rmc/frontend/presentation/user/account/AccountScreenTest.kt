package rmc.frontend.presentation.user.account

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import kotlinx.coroutines.flow.Flow
import org.junit.Rule
import org.junit.Test
import rmc.frontend.data.local.AuthManagerMock
import rmc.frontend.data.remote.ApiClientMock
import rmc.frontend.plugins.navigation.Screen
import rmc.frontend.repositories.UserRepository

class AccountScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun userInfo_shouldBeDisplayed() {
        val viewModel = AccountViewModel(
            userRepository = UserRepository(ApiClientMock().apply {
                getResponse = """
                    {
                        "id" : 1,
                        "userType": "CUSTOMER",
                        "addresses": [],
                        "firstName": "John",
                        "lastName": "Doe",
                        "email": "john.doe@example.com",
                        "phone": "1234567890",
                        "password": "password",
                        "userType": "CUSTOMER",
                        "renterRightsRequested": false,
                        "userPoints": 100
                    }
                """.trimIndent()
            }),
            authManager = AuthManagerMock()
        )

        viewModel.loadUser()

        composeTestRule.setContent {
            val backStack = rememberNavBackStack(Screen.Account)
            AccountScreenContent(viewModel = viewModel, backStack = backStack)
        }

        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("AccountUserName").assertIsDisplayed()
        composeTestRule.onNodeWithTag("AccountUserEmail").assertIsDisplayed()
    }

    @Test
    fun clickingOnNavigationRows_shouldNavigate() {
        lateinit var backStack: NavBackStack<NavKey>

        composeTestRule.setContent {
            backStack = rememberNavBackStack(Screen.Account)
            AccountScreen(backStack = backStack)
        }

        composeTestRule.onNodeWithTag("AccountRow_add_address").performClick()
        composeTestRule.runOnIdle {
            assert(backStack.last() is Screen.Address)
        }

        composeTestRule.onNodeWithTag("AccountRow_my_cars").performClick()
        composeTestRule.runOnIdle {
            assert(backStack.last() is Screen.PersonalCars)
        }

        composeTestRule.onNodeWithTag("AccountRow_my_rentals").performClick()
        composeTestRule.runOnIdle {
            assert(backStack.last() is Screen.MyRentals)
        }
    }
}
