package rmc.frontend.repositories

import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType.Application.Json
import io.ktor.http.contentType
import rmc.frontend.data.remote.KtorApi
import rmc.frontend.data.remote.advertisement.AdvertisementResponse
import rmc.frontend.data.remote.user.CreateUser
import rmc.frontend.data.remote.user.LoginRequest
import rmc.frontend.data.remote.user.LoginResponse
import rmc.frontend.data.remote.user.UserResponse

class UserRepository(
    private val api: KtorApi = KtorApi.instance
) {

    private val baseUrl = "http://10.0.2.2:8080"

    suspend fun loginUser(email: String, password: String): LoginResponse {
        val requestBody = LoginRequest(email, password)
        return api.client.post("$baseUrl/login") {
            setBody(requestBody)
            contentType(Json)
        }.body()
    }

    suspend fun signupUser(user: CreateUser): UserResponse {
        return api.client.post("$baseUrl/signup") {
            setBody(user)
            contentType(Json)
        }.body()
    }
}