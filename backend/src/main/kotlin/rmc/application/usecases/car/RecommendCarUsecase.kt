package rmc.application.usecases.car

import rmc.domain.ai.ClientInterface
import rmc.domain.repositories.CarRepositoryInterface

class RecommendCarUsecase(
    private val carRepository: CarRepositoryInterface,
    private val ollamaClient: ClientInterface,
) {
    suspend operator fun invoke(userMessage: String): String {
        val cars = carRepository.getAll()

        val context =
            buildString {
                appendLine("Je bent een autoadviseur. Hier is de lijst met beschikbare auto's:")
                cars.forEach {
                    appendLine("- ${it.brand} ${it.model}, brandstof: ${it.fuelType}. kilometerstand: ${it.mileage}")
                }
                appendLine("Gebruik deze informatie om advies te geven op basis van de vraag.")
            }

        return ollamaClient.ask(context, userMessage)
    }
}
