package rmc.infrastructure.ollama.dto

import kotlinx.serialization.Serializable

@Serializable
data class OllamaResponse(
    val model: String,
    val createdAt: String? = null,
    val message: OllamaMessageResponse? = null,
    val done: Boolean,
)
