package rmc.frontend.presentation.advertisement.reserve

import rmc.frontend.data.remote.rental.CreateReservation
import rmc.frontend.presentation.framework.viewmodel.BaseViewModel
import rmc.frontend.repositories.ReservationRepository

class CreateReservationViewModel(
    private val reservationRepository: ReservationRepository
) : BaseViewModel<CreateReservationUiState>(CreateReservationUiState()) {

    var onSuccess: (() -> Unit)? = null

    fun createReservation() {
        if (uiState.pickUpDate.isBlank() || uiState.returningDate.isBlank()) {
            setError("Pick-up and returning dates are required")
            return
        }

        if (uiState.advertisementId.isBlank()) {
            setError("Advertisement ID is required")
            return
        }

        launchWithErrorHandling {
            try {
                val reservation = CreateReservation(
                    advertisementId = uiState.advertisementId.toInt(),
                    pickUpDate = uiState.pickUpDate,
                    returningDate = uiState.returningDate
                )

                reservationRepository.createReservation(reservation)
                onSuccess?.invoke()

            } catch (e: Exception) {
                setError(e.message ?: "Reservation creation failed")
            }
        }
    }

    fun updateAdvertisement(adId: String) {
        _uiState = uiState.copy(advertisementId = adId)
    }

    fun updatePickUpDate(date: String) {
        _uiState = uiState.copy(pickUpDate = date)
    }

    fun updateReturningDate(date: String) {
        _uiState = uiState.copy(returningDate = date)
    }

    override fun setLoading(value: Boolean) {
        _uiState = uiState.copy(loading = value)
    }

    override fun setError(message: String?) {
        _uiState = uiState.copy(error = message)
    }
}
