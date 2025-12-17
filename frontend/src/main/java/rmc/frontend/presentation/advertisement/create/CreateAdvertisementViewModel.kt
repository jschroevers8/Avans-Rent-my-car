package rmc.frontend.presentation.advertisement.create

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import rmc.frontend.data.remote.advertisement.CreateAdvertisement
import rmc.frontend.repositories.AdvertisementRepository
import rmc.frontend.repositories.CarRepository
import rmc.frontend.repositories.UserRepository


class CreateAdvertisementViewModel(
    private val userRepository: UserRepository,
    private val carRepository: CarRepository,
    private val advertisementRepository: AdvertisementRepository
) : ViewModel() {

    var loading = mutableStateOf(false)
    var error = mutableStateOf<String?>(null)
    var onSuccess: (() -> Unit)? = null

    var uiState = mutableStateOf(CreateAdvertisementUiState())
        private set

    init {
        loadUserAddress()
        loadUserCars()
    }

    private fun update(transform: (CreateAdvertisementUiState) -> CreateAdvertisementUiState) {
        uiState.value = transform(uiState.value)
    }

    private fun loadUserAddress() {
        viewModelScope.launch {
            val user = userRepository.getUser()

            user.addresses.let { address ->
                update {
                    it.copy(
                        addresses = address,
                    )
                }
            }
        }
    }

    private fun loadUserCars() {
        viewModelScope.launch {
            val personalCars = carRepository.getPersonalCars()

            personalCars.let { carResponses ->
                update {  it.copy(
                    cars = carResponses,
                ) }
            }
        }
    }

    fun onCarIdChanged(value: String) = update { it.copy(carId = value) }
    fun onAddressIdChanged(value: String) = update { it.copy(addressId = value) }
    fun onAvailableFromChanged(value: String) = update { it.copy(availableFrom = value) }
    fun onAvailableUntilChanged(value: String) = update { it.copy(availableUntil = value) }
    fun onPriceChanged(value: String) = update { it.copy(price = value) }

    fun createAdvertisement() {
        viewModelScope.launch {
            val state = uiState.value

            if (
                state.carId.isBlank() ||
                state.addressId.isBlank() ||
                state.availableFrom.isBlank() ||
                state.availableUntil.isBlank() ||
                state.price.isBlank()
            ) {
                error.value = "Please fill in all fields"
                return@launch
            }

            loading.value = true
            error.value = null

            try {
                val advertisement = CreateAdvertisement(
                    carId = state.carId.toInt(),
                    addressId = state.addressId.toInt(),
                    availableFrom = "${state.availableFrom}T00:00:00",
                    availableUntil = "${state.availableUntil}T00:00:00",
                    price = state.price.toDouble()
                )

                advertisementRepository.createAdvertisement(advertisement)

                loading.value = false
                onSuccess?.invoke()

            } catch (e: Exception) {
                loading.value = false
                error.value = "Advertisement creation failed: ${e.message}"
            }
        }
    }

}