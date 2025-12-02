package rmc.presentation.routes.user

import io.ktor.http.HttpStatusCode
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import rmc.application.usecases.user.ApproveRenterRightsUsecase
import rmc.infrastructure.plugins.userId

fun Route.approveRenterRoute(approveRenterRightsUsecase: ApproveRenterRightsUsecase) {
    // TODO fix een pagina waar je ze allemaal kan opvragen
    post("/admin/renter-requests/{userId}/approve") {
        val userId = call.parameters["userId"]!!.toInt()

        approveRenterRightsUsecase(call.userId, userId)

        call.respond(HttpStatusCode.OK, "Renter rights approved")
    }
}
