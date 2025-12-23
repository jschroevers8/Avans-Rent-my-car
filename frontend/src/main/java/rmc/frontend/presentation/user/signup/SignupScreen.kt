package rmc.frontend.presentation.user.signup

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
 import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import rmc.frontend.presentation.framework.components.button.RmcPrimaryButton
import rmc.frontend.presentation.framework.components.text.RmcClickableText
import rmc.frontend.presentation.user.components.RmcLogoHeader
import rmc.frontend.presentation.framework.components.RmcScreen
import rmc.frontend.presentation.framework.components.input.RmcTextField
import rmc.frontend.presentation.framework.theme.RmcColors
import rmc.frontend.presentation.user.components.TermsText
import org.koin.androidx.compose.koinViewModel
import rmc.frontend.plugins.navigation.Screen

@Composable
fun SignupScreen(backStack: NavBackStack<NavKey>, previousScreen: NavKey?) {
    val viewModel: SignupViewModel = koinViewModel()
    val state = viewModel.uiState

    viewModel.onSuccess = {
        if (previousScreen != null) {
            backStack.add(previousScreen)
        } else {
            backStack.add(Screen.AvailableAdvertisements)
        }
    }

    RmcScreen (backStack = backStack) {
        RmcLogoHeader()

        RmcTextField(state.firstName, "First Name", viewModel.updateState { value -> copy(firstName = value) })
        Spacer(Modifier.height(16.dp))

        RmcTextField(state.lastName, "Last Name", viewModel.updateState { value -> copy(lastName = value) })
        Spacer(Modifier.height(16.dp))

        RmcTextField(state.email, "Email", viewModel.updateState { value -> copy(email = value) })
        Spacer(Modifier.height(16.dp))

        RmcTextField(state.phoneNumber, "Phone Number", viewModel.updateState { value -> copy(phoneNumber = value) })
        Spacer(Modifier.height(16.dp))

        RmcTextField(
            state.password,
            "Password",
            viewModel.updateState { value -> copy(password = value) },
            PasswordVisualTransformation()
        )

        Spacer(Modifier.height(28.dp))

        RmcPrimaryButton(
            text = "Sign Up",
            loading = state.loading,
            onClick = viewModel::signup
        )

        state.error?.let {
            Spacer(Modifier.height(16.dp))
            Text(it, color = RmcColors.Error)
        }

        Spacer(modifier = Modifier.height(24.dp))

        TermsText()

        Spacer(modifier = Modifier.height(16.dp))

        val annotatedSignIn = buildAnnotatedString {
            append("Already have an account? ")
            withStyle(SpanStyle(color = Color(0xFFD32F2F), fontWeight = FontWeight.Bold)) {
                append("Login now!")
            }
            addStringAnnotation("LOGIN", "login", length - "Login now!".length, length)
        }

        RmcClickableText(
            text = annotatedSignIn,
            modifier = Modifier.fillMaxWidth(),
            onClick = { offset ->
                annotatedSignIn
                    .getStringAnnotations(tag = "LOGIN", start = offset, end = offset)
                    .firstOrNull()
                    ?.let {
                        backStack.add(Screen.Login(previousScreen as Screen?))
                    }
            }
        )
    }
}
