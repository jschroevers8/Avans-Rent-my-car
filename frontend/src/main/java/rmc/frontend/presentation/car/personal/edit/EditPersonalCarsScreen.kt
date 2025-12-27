package rmc.frontend.presentation.car.create

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import coil.compose.AsyncImage
import org.koin.androidx.compose.koinViewModel
import rmc.frontend.data.remote.car.BodyType
import rmc.frontend.data.remote.car.FuelType
import rmc.frontend.plugins.navigation.Screen
import rmc.frontend.presentation.car.personal.edit.EditPersonalCarsViewModel
import rmc.frontend.presentation.framework.camera.rememberCameraController
import rmc.frontend.presentation.framework.components.button.RmcPrimaryButton
import rmc.frontend.presentation.framework.components.RmcScreen
import rmc.frontend.presentation.framework.components.input.RmcTextField
import rmc.frontend.presentation.framework.components.input.SelectDropdownField
import rmc.frontend.presentation.framework.components.text.HeaderText
import rmc.frontend.presentation.framework.theme.RmcColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditPersonalCarScreen(
    backStack: NavBackStack<NavKey>,
    carId: Int
) {
    val viewModel: EditPersonalCarsViewModel = koinViewModel()
    val state = viewModel.uiState

    LaunchedEffect(carId) {
        viewModel.loadCar(carId)
    }

    viewModel.onSuccess = {
        backStack.add(Screen.AvailableAdvertisements)
    }

    val filePickerLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { viewModel.addCarImage(it.toString()) }
    }

    val openCamera = rememberCameraController { uri ->
        viewModel.addCarImage(uri.toString())
    }

    RmcScreen(backStack = backStack) {
        HeaderText("Edit your Car")
        Spacer(Modifier.height(24.dp))

        // Brand
        RmcTextField(
            value = state.brand,
            placeholder = "Brand",
            onValueChange = viewModel.updateState { copy(brand = it) }
        )

        Spacer(Modifier.height(16.dp))

        // Model
        RmcTextField(
            value = state.model,
            placeholder = "Model",
            onValueChange = viewModel.updateState { copy(model = it) }
        )

        Spacer(Modifier.height(16.dp))

        // Model Year
        RmcTextField(
            value = state.modelYear,
            placeholder = "Model Year",
            onValueChange = viewModel.updateState { copy(modelYear = it) }
        )

        Spacer(Modifier.height(16.dp))

        // License Plate
        RmcTextField(
            value = state.licensePlate,
            placeholder = "License Plate",
            onValueChange = viewModel.updateState { copy(licensePlate = it) }
        )

        Spacer(Modifier.height(16.dp))

        // Mileage
        RmcTextField(
            value = state.mileage,
            placeholder = "Mileage",
            onValueChange = viewModel.updateState { copy(mileage = it) }
        )

        Spacer(Modifier.height(20.dp))

        // Fuel Type
        SelectDropdownField(
            value = state.fuelType,
            placeholder = "Fuel type",
            options = FuelType.entries,
            onSelect = viewModel.updateState { copy(fuelType = it) }
        )

        Spacer(Modifier.height(16.dp))

        // Body Type
        SelectDropdownField(
            value = state.bodyType,
            placeholder = "Body Type",
            options = BodyType.entries,
            onSelect = viewModel.updateState { copy(bodyType = it) }
        )

        Spacer(Modifier.height(20.dp))

        // Upload / Camera Buttons
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(
                onClick = { filePickerLauncher.launch("image/*") },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2C2C2C)),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(1f).height(55.dp)
            ) { Text("Upload Photo", color = Color.White) }

            Button(
                onClick = openCamera,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2C2C2C)),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.weight(1f).height(55.dp)
            ) { Text("Take Photo", color = Color.White) }
        }

        Spacer(Modifier.height(16.dp))

        if (state.carImages.isNotEmpty()) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(state.carImages) { image ->
                    AsyncImage(
                        model = image,
                        contentDescription = null,
                        modifier = Modifier
                            .size(100.dp)
                            .background(Color.DarkGray, RoundedCornerShape(8.dp))
                    )
                }
            }
        }

        Spacer(Modifier.height(32.dp))

        RmcPrimaryButton("Save Changes") {
            viewModel.updateCar()
        }

        state.error?.let {
            Spacer(Modifier.height(16.dp))
            Text(it, color = RmcColors.Error)
        }
    }
}
