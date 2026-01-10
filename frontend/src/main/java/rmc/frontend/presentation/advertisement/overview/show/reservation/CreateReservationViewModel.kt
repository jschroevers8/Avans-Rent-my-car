package rmc.frontend.presentation.advertisement.overview.show.reservation

import rmc.frontend.data.remote.rental.CreateReservation
import rmc.frontend.presentation.framework.viewmodel.BaseViewModel
import rmc.frontend.repositories.ReservationRepository

class CreateReservationViewModel(
    private val reservationRepository: ReservationRepository
) : BaseViewModel<CreateReservationUiState>(CreateReservationUiState()) {

    var onSuccess: (() -> Unit)? = null

    fun createReservation(advertisementId: Int) {
        launchWithErrorHandling {
            try {
                val reservation = CreateReservation(
                    advertisementId = advertisementId,
                    pickUpDate = "${uiState.pickUpDate}T00:00:00",
                    returningDate = "${uiState.returningDate}T00:00:00",
                )

                reservationRepository.createReservation(reservation)
                onSuccess?.invoke()

            } catch (e: Exception) {
                setError(e.message ?: "Reservation creation failed")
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
