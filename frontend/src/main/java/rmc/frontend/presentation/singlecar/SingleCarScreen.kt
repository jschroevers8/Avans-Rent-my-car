package rmc.frontend.presentation.singlecar

import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import org.koin.androidx.compose.koinViewModel
import rmc.frontend.presentation.user.signup.SignupViewModel

@Composable
fun SingleCarScreen(
    backStack: NavBackStack<NavKey>,
    advertisementId: Int? = null,
) {
    if (advertisementId == null) {
        backStack.add(Screen.Cars)
    }

    val viewModel: SingleCarViewModel = koinViewModel()

    val advertisement = viewModel.advertisement.collectAsState()
    val loading = viewModel.loading.collectAsState()
    val error = viewModel.error.collectAsState()

    LaunchedEffect(advertisementId) {
        viewModel.loadAdvertisement(advertisementId!!)
    }

    when {
        loading.value -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        error.value != null -> {
            Text(
                text = error.value!!,
                color = Color.Red,
                modifier = Modifier.padding(16.dp)
            )
        }

        advertisement.value != null -> {
            SingleCarContent(
                backStack = backStack,
                advertisement = advertisement.value!!
            )
        }
    }
}
