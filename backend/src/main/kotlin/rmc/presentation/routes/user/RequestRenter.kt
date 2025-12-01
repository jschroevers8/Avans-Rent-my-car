package rmc.presentation.routes.user

import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import rmc.application.usecases.user.RequestRenterRightsUsecase
import rmc.infrastructure.plugins.userId

fun Route.requestRenterRoute(
    requestRenterRightsUsecase: RequestRenterRightsUsecase
) {
    post("/user/request-renter") {
        requestRenterRightsUsecase(call.userId)

        call.respond(HttpStatusCode.OK, "Renter rights requested")
    }
}
