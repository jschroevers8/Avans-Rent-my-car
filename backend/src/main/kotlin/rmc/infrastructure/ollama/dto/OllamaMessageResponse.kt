package rmc.infrastructure.ollama.dto

import kotlinx.serialization.Serializable

@Serializable
data class OllamaMessageResponse(
    val role: String,
    val content: String,
)
