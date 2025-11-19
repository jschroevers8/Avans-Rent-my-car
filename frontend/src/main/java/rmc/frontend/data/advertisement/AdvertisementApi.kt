package rmc.frontend.data.advertisement

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import rmc.frontend.data.advertisement.dto.AdvertisementResponse

object AdvertisementApi {
    private val client =
        HttpClient(CIO) {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                    },
                )
            }
        }

    suspend fun getAdvertisements(): List<AdvertisementResponse> = client.get("http://localhost:8080/advertisement/all").body()
}
