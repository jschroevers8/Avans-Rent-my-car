package rmc.presentation.routes.user

import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import rmc.application.usecases.user.GetAllOpenRenterRequestsUsecase
import rmc.infrastructure.plugins.userId
import rmc.presentation.mappers.toResponse

fun Route.getAllOpenRenterRequestsRoute(getAllOpenRenterRequestsUsecase: GetAllOpenRenterRequestsUsecase) {
    post("/admin/renter-requests") {
        val users = getAllOpenRenterRequestsUsecase(call.userId)

        call.respond(HttpStatusCode.OK, users.map { it.toResponse() })
    }
}
