package rmc.frontend.repositories

import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType.Application.Json
import io.ktor.http.contentType
import rmc.frontend.data.remote.KtorApi
import rmc.frontend.data.remote.user.CreateUser
import rmc.frontend.data.remote.user.LoginRequest
import rmc.frontend.data.remote.user.LoginResponse
import rmc.frontend.data.remote.user.UserResponse

class UserRepository(
    private val api: KtorApi
) {

    private val baseUrl = "http://10.0.2.2:8080"

    suspend fun loginUser(email: String, password: String): LoginResponse {
        val requestBody = LoginRequest(email, password)
        return api.post("$baseUrl/login", requestBody)
    }

    suspend fun signupUser(user: CreateUser): UserResponse {
        return api.post("$baseUrl/signup", user)
    }

    suspend fun getUser(): UserResponse {
        return api.get("$baseUrl/user")
    }
}