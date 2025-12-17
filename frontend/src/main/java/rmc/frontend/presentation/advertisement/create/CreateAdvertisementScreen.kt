package rmc.frontend.presentation.advertisement.create

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import org.koin.androidx.compose.koinViewModel
import rmc.frontend.presentation.framework.components.RmcPrimaryButton
import rmc.frontend.presentation.framework.components.RmcScreen
import rmc.frontend.presentation.framework.components.input.DatePickerField
import rmc.frontend.presentation.framework.components.input.RmcTextField
import rmc.frontend.presentation.framework.components.input.SelectDropdownField
import rmc.frontend.presentation.framework.components.text.HeaderText
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreateAdvertisementScreen(backStack: NavBackStack<NavKey>) {
    val viewModel: CreateAdvertisementViewModel = koinViewModel()
    val state = viewModel.uiState.value

    RmcScreen(backStack = backStack) {
        HeaderText("Create Advertisement")

        Spacer(Modifier.height(24.dp))

        SelectDropdownField(
            value = state.cars.find { it.id.toString() == state.carId },
            placeholder = "Select car",
            options = state.cars,
            labelMapper = { car -> "${car.brand} ${car.model}" },
            onSelect = { selected ->
                viewModel.onCarIdChanged(selected.id.toString())
            }
        )

        Spacer(Modifier.height(16.dp))

        SelectDropdownField(
            value = state.addresses.find { it.id.toString() == state.addressId },
            placeholder = "Select address",
            options = state.addresses,
            labelMapper = { address -> "${address.street} ${address.houseNumber}" },
            onSelect = { selected ->
                viewModel.onAddressIdChanged(selected.id.toString())
            }
        )

        Spacer(Modifier.height(16.dp))

        DatePickerField(
            text = state.availableFrom,
            placeholder = "Select Available From",
            onDateSelected = viewModel::onAvailableFromChanged,
            dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        )

        Spacer(Modifier.height(16.dp))

        DatePickerField(
            text = state.availableUntil,
            placeholder = "Select Available Until",
            onDateSelected = viewModel::onAvailableUntilChanged,
            dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        )

        Spacer(Modifier.height(16.dp))

        RmcTextField(state.price, "Price", viewModel::onPriceChanged)

        Spacer(Modifier.height(32.dp))

        RmcPrimaryButton("Create Advertisement") {
            viewModel.createAdvertisement()
        }
    }
}
