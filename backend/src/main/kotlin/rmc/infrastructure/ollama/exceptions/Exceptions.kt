package rmc.infrastructure.ollama.exceptions

class OllamaModelNotAvailableException(
    message: String,
) : RuntimeException(message)

class OllamaUrlNotAvailableException(
    message: String,
) : RuntimeException(message)

class OllamaNotAvailableException(
    message: String,
) : RuntimeException(message)
