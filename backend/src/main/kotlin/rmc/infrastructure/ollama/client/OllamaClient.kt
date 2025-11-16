package rmc.infrastructure.ollama.client

import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsChannel
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.utils.io.readUTF8Line
import kotlinx.serialization.json.Json
import rmc.domain.ai.ClientInterface
import rmc.infrastructure.ollama.dto.OllamaResponse
import rmc.infrastructure.ollama.exceptions.OllamaModelNotAvailableException
import rmc.infrastructure.ollama.exceptions.OllamaNotAvailableException
import rmc.infrastructure.ollama.exceptions.OllamaUrlNotAvailableException

class OllamaClient(
    private val httpClient: HttpClient,
    private val model: String?,
    private val url: String?,
) : ClientInterface {
    private val json =
        Json {
            ignoreUnknownKeys = true
        }

    override suspend fun ask(
        systemPrompt: String,
        userMessage: String,
    ): String {
        if (model == null) {
            throw OllamaModelNotAvailableException("AI not available at the moment")
        }

        if (url == null) {
            throw OllamaUrlNotAvailableException("AI not available at the moment")
        }

        val jsonBody =
            """
            {
              "model": "$model",
              "messages": [
                {"role": "system", "content": ${Json.encodeToString(systemPrompt)}},
                {"role": "user", "content": ${Json.encodeToString(userMessage)}}
              ]
            }
            """.trimIndent()

        val response =
            httpClient.post(url) {
                contentType(ContentType.Application.Json)
                setBody(jsonBody)
            }

        val channel = response.bodyAsChannel()
        val fullAnswer = StringBuilder()

        while (!channel.isClosedForRead) {
            val line = channel.readUTF8Line() ?: break
            if (line.isBlank()) continue

            try {
                val parsed = json.decodeFromString(OllamaResponse.serializer(), line)
                parsed.message?.content?.let { fullAnswer.append(it) }

                if (parsed.done) break
            } catch (e: Exception) {
                throw OllamaNotAvailableException("AI not available at the moment")
            }
        }

        return fullAnswer.toString().trim()
    }
}
