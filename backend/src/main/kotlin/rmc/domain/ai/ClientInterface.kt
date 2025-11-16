package rmc.domain.ai

interface ClientInterface {
    suspend fun ask(
        systemPrompt: String,
        userMessage: String,
    ): String
}
