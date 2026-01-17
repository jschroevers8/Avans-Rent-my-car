package rmc.frontend.presentation.rental.myrentals

import rmc.frontend.presentation.framework.viewmodel.BaseViewModel
import rmc.frontend.repositories.RentalRepository

class MyRentalsViewModel(
    private val rentalRepository: RentalRepository
) : BaseViewModel<MyRentalsUiState>(MyRentalsUiState()) {

    fun loadRentals() {
        launchWithErrorHandling {
            val rentals = rentalRepository.getUserRentals()
            _uiState = uiState.copy(rentals = rentals)
        }
    }

    override fun setLoading(value: Boolean) {
        _uiState = uiState.copy(loading = value)
    }

    override fun setError(message: String?) {
        _uiState = uiState.copy(error = message)
    }
}

