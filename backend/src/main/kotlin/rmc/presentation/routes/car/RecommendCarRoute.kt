package rmc.presentation.routes.car

import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import rmc.application.usecases.car.RecommendCarUsecase
import rmc.presentation.dto.car.RecommendCar
import rmc.presentation.dto.car.RecommendCarResponse

fun Route.recommendCarRoute(recommendCarUsecase: RecommendCarUsecase) {
    route("/car") {
        post("/recommend") {
            val request = call.receive<RecommendCar>()

            val (responseText, carId) = recommendCarUsecase(request.message)

            call.respond(RecommendCarResponse(message = responseText, carId = carId))
        }
    }
}
