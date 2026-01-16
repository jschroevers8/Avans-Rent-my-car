package rmc.frontend.repositories

import rmc.frontend.data.remote.KtorApi
import rmc.frontend.data.remote.rental.CreateRental
import rmc.frontend.data.remote.rental.RegisterRentalTrip
import rmc.frontend.data.remote.rental.RentalResponse
import rmc.frontend.data.remote.rental.RentalTripResponse

class RentalRepository(
    private val api: KtorApi
) {

    private val baseUrl = "http://10.0.2.2:8080"

    suspend fun createRental(rental: CreateRental): RentalResponse {
        return api.post("$baseUrl/rent/advertisement", rental)
    }

    suspend fun getUserRentals(): List<RentalResponse> {
        return api.get("$baseUrl/rental/user")
    }

    suspend fun registerRentalTrip(trip: RegisterRentalTrip): RentalTripResponse {
        return api.post("$baseUrl/rental/trip/register", trip)
    }
}
