package rmc.frontend.repositories

import io.ktor.client.call.body
import io.ktor.client.request.get
import rmc.frontend.data.remote.KtorApi
import rmc.frontend.data.remote.address.CreateAddress
import rmc.frontend.data.remote.advertisement.AdvertisementResponse
import rmc.frontend.data.remote.advertisement.CreateAdvertisement
import rmc.frontend.data.remote.advertisement.CreateAdvertisementResponse
import rmc.frontend.data.remote.rental.CreateReservation
import rmc.frontend.data.remote.rental.RentalResponse

class ReservationRepository(
    private val api: KtorApi
) {

    private val baseUrl = "http://10.0.2.2:8080"

    suspend fun createReservation(rental: CreateReservation): RentalResponse {
        return api.post("$baseUrl/rent/advertisement", rental)
    }
}
