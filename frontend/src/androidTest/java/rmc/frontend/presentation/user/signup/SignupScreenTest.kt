package rmc.frontend.presentation.user.signup

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import org.junit.Rule
import org.junit.Test
import rmc.frontend.data.remote.ApiClientMock
import rmc.frontend.plugins.navigation.Screen
import rmc.frontend.repositories.UserRepository

class SignupScreenTest() {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun signupError_shouldBeVisible() {
        val errorMessage = "Email field cannot be empty"
        composeTestRule.setContent {
            val backStack = rememberNavBackStack(Screen.Signup(null))
            SignupContent(
                state = SignupUiState(error = errorMessage),
                onFirstNameChange = {},
                onLastNameChange = {},
                onEmailChange = {},
                onPhoneNumberChange = {},
                onPasswordChange = {},
                onSignupClick = {},
                onLoginClick = {},
                backStack = backStack
            )
        }

        composeTestRule.onNodeWithTag("errorMessage").assertIsDisplayed()
        composeTestRule.onNodeWithTag("errorMessage").assertTextEquals(errorMessage)
    }

    @Test
    fun signupFields_shouldNavigateOnSuccess() {
        val fakeApiClient = ApiClientMock().apply {
            postResponse = """
            {
                "id": 1,
                "email": "john.doe@example.com",
                "firstName": "John",
                "lastName": "Doe",
                "phone": "0612345678",
                "userType": "RENTER",
                "password": "Password123!",
                "userPoints": 0,
                "renterRightsRequested": false
            }
        """.trimIndent()
        }

        val userRepository = UserRepository(fakeApiClient)
        val viewModel = SignupViewModel(userRepository)

        var navigated = false
        viewModel.onSuccess = { navigated = true }

        composeTestRule.setContent {
            val backStack = rememberNavBackStack(Screen.Signup())
            SignupContent(
                state = viewModel.uiState,
                onFirstNameChange = viewModel.updateState { copy(firstName = it) },
                onLastNameChange = viewModel.updateState { copy(lastName = it) },
                onEmailChange = viewModel.updateState { copy(email = it) },
                onPhoneNumberChange = viewModel.updateState { copy(phoneNumber = it) },
                onPasswordChange = viewModel.updateState { copy(password = it) },
                onSignupClick = { viewModel.signup() },
                onLoginClick = {},
                backStack = backStack
            )
        }

        composeTestRule.onNodeWithTag("firstNameField").performTextInput("John")
        composeTestRule.onNodeWithTag("lastNameField").performTextInput("Doe")
        composeTestRule.onNodeWithTag("emailField").performTextInput("john.doe@example.com")
        composeTestRule.onNodeWithTag("phoneNumberField").performTextInput("0612345678")
        composeTestRule.onNodeWithTag("passwordField").performTextInput("Password123!")

        composeTestRule.onNodeWithTag("signupButton").performClick()

        composeTestRule.runOnIdle {
            assert(navigated) { "Expected onSuccess to be called after successful signup" }
            assert(viewModel.uiState.error == null) { "Expected no error after signup" }
        }
    }

    @Test
    fun loginClick_shouldNavigateToLoginScreen() {
        lateinit var backStack: NavBackStack<NavKey>

        composeTestRule.setContent {
            backStack = rememberNavBackStack(
                Screen.Signup()
            )

            SignupContent(
                state = SignupUiState(),
                onFirstNameChange = {},
                onLastNameChange = {},
                onEmailChange = {},
                onPhoneNumberChange = {},
                onPasswordChange = {},
                onSignupClick = {},
                onLoginClick = {
                    backStack.add(Screen.Login())
                },
                backStack = backStack
            )
        }

        composeTestRule.onNodeWithTag("loginText").performClick()

        composeTestRule.runOnIdle {
            val current = backStack.last()
            assert(current is Screen.Login) {
                "Expected current screen to be Login, but was $current"
            }
        }
    }
}
