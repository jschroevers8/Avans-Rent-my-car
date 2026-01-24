package rmc.frontend.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.http.content.OutgoingContent
import io.ktor.utils.io.*

class ApiClientMock : ApiClient {

    var getResponse: String = ""
    var postResponse: String = ""
    var postWithoutBodyResponse: String = ""

    private val client = HttpClient(
        MockEngine { request ->
            val body = when (request.method) {
                HttpMethod.Get -> getResponse
                HttpMethod.Post ->
                    if (request.body is OutgoingContent.NoContent)
                        postWithoutBodyResponse
                    else
                        postResponse
                else -> ""
            }

            respond(
                content = ByteReadChannel(body),
                status = HttpStatusCode.OK,
                headers = headersOf(
                    HttpHeaders.ContentType,
                    ContentType.Application.Json.toString()
                )
            )
        }
    )

    override suspend fun get(url: String): HttpResponse =
        client.get(url)

    override suspend fun postWithoutBody(url: String): HttpResponse =
        client.post(url)

    override suspend fun post(url: String, body: String): HttpResponse =
        client.post(url) {
            setBody(body)
            contentType(ContentType.Application.Json)
        }
}
