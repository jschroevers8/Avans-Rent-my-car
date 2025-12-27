package rmc.frontend.repositories

import rmc.frontend.data.remote.KtorApi
import rmc.frontend.data.remote.user.CreateAddressRequest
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

    suspend fun requestRenter() {
        return api.postWithoutBody("$baseUrl/user/request-renter")
    }

    suspend fun getUser(): UserResponse {
        return api.get("$baseUrl/user")
    }

    suspend fun createAddress(address: CreateAddressRequest) {
        return api.post("$baseUrl/user/address/create", address)
    }

    suspend fun getRenterRequests(): List<UserResponse> {
        return api.get("$baseUrl/admin/renter-requests")
    }

    suspend fun acceptRenterRequest(id: Int) {
        return api.postWithoutBody("$baseUrl/admin/renter-requests/$id/approve")
    }
}