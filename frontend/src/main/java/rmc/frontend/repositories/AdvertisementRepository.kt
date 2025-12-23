package rmc.frontend.repositories

import io.ktor.client.call.body
import io.ktor.client.request.get
import rmc.frontend.data.remote.KtorApi
import rmc.frontend.data.remote.advertisement.AdvertisementResponse
import rmc.frontend.data.remote.advertisement.CreateAdvertisement
import rmc.frontend.data.remote.advertisement.CreateAdvertisementResponse

class AdvertisementRepository(
    private val api: KtorApi
) {

    private val baseUrl = "http://10.0.2.2:8080"

    suspend fun getAllAdvertisements(): List<AdvertisementResponse> {
        return api.client
            .get("$baseUrl/advertisement/all")
            .body()
    }

    suspend fun getAdvertisementById(id: Int): AdvertisementResponse {
        return api.get("$baseUrl/advertisement/show/$id")
    }

    suspend fun createAdvertisement(advertisement: CreateAdvertisement): CreateAdvertisementResponse {
        return api.post("$baseUrl/advertisement/create", advertisement)
    }
}
