package rmc.presentation.routes.rental

import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.route
import rmc.application.usecases.rental.GetUserRentalsUsecase
import rmc.infrastructure.plugins.userId
import rmc.presentation.mappers.toResponse

fun Route.getUserRentalsRoute(getUserRentalsUsecase: GetUserRentalsUsecase) {
    route("/rental") {
        get("/user") {
            val userId = call.userId
            val rentals = getUserRentalsUsecase(userId)

            call.respond(HttpStatusCode.OK, rentals.map { it.toResponse() })
        }
    }
}
