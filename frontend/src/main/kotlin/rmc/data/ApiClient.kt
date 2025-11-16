package rmc.data

import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(val email: String, val password: String)

@Serializable
data class LoginResponse(val token: String? = null, val error: String? = null)

object ApiClient {
    private val client =
        HttpClient(CIO) {
            install(ContentNegotiation) {
                json()
            }
        }

    suspend fun login(
        username: String,
        password: String,
    ): LoginResponse {
        return try {
            client.post("http://localhost:8080/login") {
                contentType(ContentType.Application.Json)
                setBody(LoginRequest(username, password))
            }.body()
        } catch (e: Exception) {
            e.printStackTrace()
            return LoginResponse(null, "Client error: ${e.message}")
        }
    }
}
