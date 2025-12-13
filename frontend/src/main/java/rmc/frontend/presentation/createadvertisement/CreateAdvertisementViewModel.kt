package rmc.frontend.presentation.createadvertisement

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf


class CreateAdvertisementViewModel : ViewModel() {

    var uiState = mutableStateOf(CreateAdvertisementUiState())
        private set

    private fun update(transform: (CreateAdvertisementUiState) -> CreateAdvertisementUiState) {
        uiState.value = transform(uiState.value)
    }

    // --- Input handlers ---
    fun onCarIdChanged(value: String) = update { it.copy(carId = value) }
    fun onAddressIdChanged(value: String) = update { it.copy(addressId = value) }
    fun onAvailableFromChanged(value: String) = update { it.copy(availableFrom = value) }
    fun onAvailableUntilChanged(value: String) = update { it.copy(availableUntil = value) }
    fun onPriceChanged(value: String) = update { it.copy(price = value) }

    // --- Advertisement creation ---
    fun createAdvertisement() {
        println("Advertisement created: ${uiState.value}")
        // TODO: voeg call naar backend toe
    }
}