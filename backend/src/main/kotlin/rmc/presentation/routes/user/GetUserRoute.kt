package rmc.presentation.routes.user

import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import rmc.application.usecases.user.GetUserUsecase
import rmc.infrastructure.plugins.userId
import rmc.presentation.mappers.toResponse

fun Route.getUserRoute(getUserUsecase: GetUserUsecase) {
    get("/user") {
        val user = getUserUsecase(call.userId)

        call.respond(HttpStatusCode.OK, user.toResponse())
    }
}
