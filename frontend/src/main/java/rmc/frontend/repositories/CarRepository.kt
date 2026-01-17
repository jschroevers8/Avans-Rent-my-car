package rmc.frontend.repositories

import android.util.Log
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType.Application.Json
import io.ktor.http.contentType
import rmc.frontend.data.remote.KtorApi
import rmc.frontend.data.remote.advertisement.AdvertisementResponse
import rmc.frontend.data.remote.car.CreateCar
import rmc.frontend.data.remote.car.CarResponse
import rmc.frontend.data.remote.car.UpdateCar
import rmc.frontend.data.remote.user.UserResponse

class CarRepository(
    private val api: KtorApi
) {
    private val baseUrl = "http://10.0.2.2:8080"

    suspend fun createCar(car: CreateCar): CarResponse {
       return api.post("$baseUrl/car/create", car)
    }

    suspend fun updateCar(car: UpdateCar): CarResponse {
        val carId = car.id

        return api.post("$baseUrl/car/update/$carId", car)
    }

    suspend fun getPersonalCars(): List<CarResponse> {
        return api.get("$baseUrl/personal/cars")
    }

    suspend fun getCarById(id: Int): CarResponse {
        return api.get("$baseUrl/car/show/$id")
    }
}
