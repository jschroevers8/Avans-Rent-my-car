package rmc.frontend.presentation.user.login

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import org.junit.Rule
import org.junit.Test
import rmc.frontend.data.local.AuthManagerMock
import rmc.frontend.data.remote.ApiClientMock
import rmc.frontend.plugins.navigation.Screen
import rmc.frontend.repositories.UserRepository

class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loginError_shouldBeVisible() {
        val errorMessage = "Email cannot be empty"

        composeTestRule.setContent {
            val backStack = rememberNavBackStack(Screen.Login())
            LoginContent(
                state = LoginUiState(error = errorMessage),
                onEmailChange = {},
                onPasswordChange = {},
                onLoginClick = {},
                onSignupClick = {},
                backStack = backStack
            )
        }

        composeTestRule.onNodeWithTag("errorMessage").assertIsDisplayed()
        composeTestRule.onNodeWithTag("errorMessage").assertTextEquals(errorMessage)
    }

    @Test
    fun loginFields_shouldNavigateOnSuccess() {
        val fakeApiClient = ApiClientMock().apply {
            postResponse = """
            {
                "token": "dummyToken"
            }
        """.trimIndent()
        }

        val userRepository = UserRepository(fakeApiClient)
        val viewModel = LoginViewModel(userRepository, authManager = AuthManagerMock())

        var navigated = false
        viewModel.onLoginSuccess = { navigated = true }

        composeTestRule.setContent {
            val backStack = rememberNavBackStack(Screen.Login())
            LoginContent(
                state = viewModel.uiState,
                onEmailChange = viewModel.updateState { copy(email = it) },
                onPasswordChange = viewModel.updateState { copy(password = it) },
                onLoginClick = { viewModel.login() },
                onSignupClick = {},
                backStack = backStack
            )
        }

        composeTestRule.onNodeWithTag("emailField").performTextInput("john.doe@example.com")
        composeTestRule.onNodeWithTag("passwordField").performTextInput("Password123!")
        composeTestRule.onNodeWithTag("loginButton").performClick()

        composeTestRule.runOnIdle {
            assert(navigated) { "Expected onLoginSuccess to be called after successful login" }
            assert(viewModel.uiState.error == null) { "Expected no error after login" }
        }
    }

    @Test
    fun signupClick_shouldNavigateToSignupScreen() {
        lateinit var backStack: NavBackStack<NavKey>

        composeTestRule.setContent {
            backStack = rememberNavBackStack(Screen.Login())

            LoginContent(
                state = LoginUiState(),
                onEmailChange = {},
                onPasswordChange = {},
                onLoginClick = {},
                onSignupClick = {
                    backStack.add(Screen.Signup())
                },
                backStack = backStack
            )
        }

        composeTestRule.onNodeWithTag("signupText").performClick()

        composeTestRule.runOnIdle {
            val current = backStack.last()
            assert(current is Screen.Signup) { "Expected current screen to be Signup, but was $current" }
        }
    }
}
