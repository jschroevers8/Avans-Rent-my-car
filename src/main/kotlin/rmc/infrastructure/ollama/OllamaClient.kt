package rmc.infrastructure.ollama

import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.utils.io.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import rmc.domain.ai.ClientInterface

@Serializable
data class OllamaMessageRequest(
    val role: String,
    val content: String
)

@Serializable
data class OllamaChatRequest(
    val model: String,
    val messages: List<OllamaMessageRequest>
)

@Serializable
data class OllamaMessageResponse(
    val role: String,
    val content: String
)

@Serializable
data class OllamaResponse(
    val model: String,
    val created_at: String? = null,
    val message: OllamaMessageResponse? = null,
    val done: Boolean
)

class OllamaClient(
    private val httpClient: HttpClient,
    private val model: String = "gemma3:4b"
): ClientInterface {
    private val json = Json {
        ignoreUnknownKeys = true
    }

    override suspend fun ask(systemPrompt: String, userMessage: String): String {
        val jsonBody = """
        {
          "model": "$model",
          "messages": [
            {"role": "system", "content": ${Json.encodeToString(systemPrompt)}},
            {"role": "user", "content": ${Json.encodeToString(userMessage)}}
          ]
        }
    """.trimIndent()

        println(jsonBody)

        val response = httpClient.post("http://localhost:11434/api/chat") {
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
                println("⚠️ Kon JSON niet parsen: $line")
            }
        }

        return fullAnswer.toString().trim()
    }
}
