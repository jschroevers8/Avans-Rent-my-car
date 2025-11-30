package rmc.presentation.routes.user

import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import rmc.application.usecases.user.CreateUserAddressUsecase
import rmc.infrastructure.plugins.userId
import rmc.presentation.dto.address.CreateAddressRequest
import rmc.presentation.mappers.toResponse

fun Route.createUserAddressRoute(createUserAddressUsecase: CreateUserAddressUsecase) {
    route("/user/address") {
        post("/create") {
            val request = call.receive<CreateAddressRequest>()

            val address = createUserAddressUsecase(request, call.userId)

            call.respond(HttpStatusCode.Created, address.toResponse())
        }
    }
}
