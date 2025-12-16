package rmc.frontend.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.client.utils.EmptyContent.contentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.flow.first
import kotlinx.serialization.json.Json
import rmc.frontend.data.local.AuthManager

class KtorApi(val authManager: AuthManager) {

    val client = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(
                Json {
                    ignoreUnknownKeys = true
                    prettyPrint = false
                }
            )
        }
    }

    suspend inline fun <reified T> get(url: String): T {
        val token = authManager.authTokenFlow.first()
        return client.get(url) {
            if (token != null) {
                header("Authorization", "Bearer $token")
            }
        }.body()
    }

    suspend inline fun <reified T, reified R> post(url: String, body: R): T {
        val token = authManager.authTokenFlow.first()
        return client.post(url) {
            setBody(body)
            contentType(io.ktor.http.ContentType.Application.Json)
            if (token != null) {
                header("Authorization", "Bearer $token")
            }
        }.body()
    }

}