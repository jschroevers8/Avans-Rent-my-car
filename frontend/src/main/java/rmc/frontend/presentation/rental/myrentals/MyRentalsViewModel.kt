package rmc.frontend.presentation.rental.myrentals

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import rmc.frontend.data.remote.rental.RegisterRentalTrip
import rmc.frontend.presentation.framework.viewmodel.BaseViewModel
import rmc.frontend.presentation.rental.create.CreateRentalUiState
import rmc.frontend.repositories.RentalRepository

class MyRentalsViewModel(
    private val rentalRepository: RentalRepository
) : BaseViewModel<MyRentalsUiState>(MyRentalsUiState()) {

    init {
        loadRentals()
    }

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

