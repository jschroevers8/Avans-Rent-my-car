package rmc.frontend.data.remote.rental

import kotlinx.serialization.Serializable

@Serializable
data class CreateReservation(
    val advertisementId: Int,
    val pickUpDate: String,
    val returningDate: String,
)
