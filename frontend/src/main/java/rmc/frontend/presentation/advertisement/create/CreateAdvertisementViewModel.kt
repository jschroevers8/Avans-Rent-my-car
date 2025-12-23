package rmc.frontend.presentation.advertisement.create

import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import rmc.frontend.data.remote.address.AddressResponse
import rmc.frontend.data.remote.advertisement.CreateAdvertisement
import rmc.frontend.data.remote.car.CarResponse
import rmc.frontend.presentation.framework.viewmodel.BaseViewModel
import rmc.frontend.repositories.AdvertisementRepository
import rmc.frontend.repositories.CarRepository
import rmc.frontend.repositories.UserRepository


class CreateAdvertisementViewModel(
    private val userRepository: UserRepository,
    private val carRepository: CarRepository,
    private val advertisementRepository: AdvertisementRepository

) : BaseViewModel<CreateAdvertisementUiState>(CreateAdvertisementUiState()) {
    var onSuccess: (() -> Unit)? = null

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            setLoading(true)
            try {
                val carsDeferred = async { carRepository.getPersonalCars() }
                val addressesDeferred = async { userRepository.getUser().addresses }

                _uiState = uiState.copy(
                    cars = carsDeferred.await(),
                    addresses = addressesDeferred.await(),
                    loading = false
                )
            } catch (e: Exception) {
                setError(e.message)
                setLoading(false)
            }
        }
    }

    fun createAdvertisement() {
        if (uiState.validate(::setError)) {
            launchWithErrorHandling {
                try {
                    val advertisement = CreateAdvertisement(
                        carId = uiState.carId.toInt(),
                        addressId = uiState.addressId.toInt(),
                        availableFrom = "${uiState.availableFrom}T00:00:00",
                        availableUntil = "${uiState.availableUntil}T00:00:00",
                        price = uiState.price.toDouble()
                    )

                    advertisementRepository.createAdvertisement(advertisement)
                    onSuccess?.invoke()
                } catch (e: Exception) {
                    setError(e.message ?: "Advertisement creation failed")
                }
            }
        }
    }

    override fun setLoading(value: Boolean) {
        _uiState = uiState.copy(loading = value)
    }

    override fun setError(message: String?) {
        _uiState = uiState.copy(error = message)
    }
}