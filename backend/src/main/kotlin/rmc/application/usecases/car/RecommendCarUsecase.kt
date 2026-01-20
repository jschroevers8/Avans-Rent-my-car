package rmc.application.usecases.car

import rmc.domain.ai.ClientInterface
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.repositories.CarRepositoryInterface
import rmc.domain.valueobjects.car.CarId

class RecommendCarUsecase(
    private val carRepository: CarRepositoryInterface,
    private val advertisementRepository: AdvertisementRepositoryInterface,
    private val ollamaClient: ClientInterface,
) {
    suspend operator fun invoke(userMessage: String): Pair<String, Int?> {
        val advertisements = advertisementRepository.getAllAvailable()

        val context = buildString {
            appendLine("Je bent een autoadviseur. Hieronder staat de lijst met beschikbare auto's:")
            advertisements.forEach {
                carRepository.findById(it.car)?.let { car ->
                    appendLine("- ${car.brand} ${car.model}, brandstof: ${car.fuelType}, kilometerstand: ${car.mileage}")
                }
            }
            appendLine()
            appendLine("Op basis van de vraag moet je één auto aanbevelen.")
            appendLine("Geef aan het einde **alleen het ID van de aanbevolen auto** in dit formaat: [ID: nummer].")
            appendLine("Nooit het ID vermelden bij de merk- of modelnaam in het advies zelf.")
            appendLine("Als er geen geschikte auto is, vermeld dan geen ID en geef een korte uitleg waarom er geen auto geschikt is.")
            appendLine("Geef altijd **precies één auto** terug als er een geschikte auto is.")
            appendLine("Houd je advies kort, duidelijk en direct gericht op de vraag.")
        }

        val aiResponse = ollamaClient.ask(context, userMessage)

        val carIdRegex = "\\[ID: (\\d+)\\]".toRegex()
        val carIdValue = carIdRegex.find(aiResponse)?.groupValues?.get(1)?.toIntOrNull()

        val advertisementId = carIdValue?.let { id ->
            advertisements.find { it.car.value == id }?.id?.value
        }

        val cleanedResponse = aiResponse.replace(carIdRegex, "").trim()

        val finalId = advertisementId ?: if (advertisements.size == 1) advertisements.first().id?.value else null

        return Pair(cleanedResponse, finalId)
    }
}
