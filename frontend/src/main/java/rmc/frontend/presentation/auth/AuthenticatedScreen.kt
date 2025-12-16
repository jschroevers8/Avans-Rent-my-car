package rmc.frontend.presentation.auth

import Screen
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import kotlinx.coroutines.flow.map
import rmc.frontend.data.local.AuthManager

@Composable
fun AuthenticatedScreen(
    authManager: AuthManager,
    backStack: NavBackStack<NavKey>,
    targetScreen: Screen,
    content: @Composable () -> Unit
) {
    val tokenFlow = authManager.authTokenFlow.map { it }
    val token by tokenFlow.collectAsState(initial = "LOADING")

    when (token) {
        "LOADING" -> { }
        null -> LaunchedEffect(Unit) { backStack.add(Screen.Login(targetScreen)) }
        else -> content()
    }
}