package rmc.frontend.repositories

import android.util.Log
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType.Application.Json
import io.ktor.http.contentType
import rmc.frontend.data.remote.KtorApi
import rmc.frontend.data.remote.car.CreateCar
import rmc.frontend.data.remote.car.CarResponse

class CarRepository(
    private val api: KtorApi
) {
    private val baseUrl = "http://10.0.2.2:8080"

    suspend fun createCar(car: CreateCar): CarResponse {
        println("test123")
        println(car)

        val response: HttpResponse = api.post("$baseUrl/car/create", car)

        println("Response status: ${response.status}")
        val body: CarResponse = response.body()
        println("Response body: $body")
        return body
    }

}
