package rmc.infrastructure.plugins

import io.github.cdimascio.dotenv.dotenv
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.HttpTimeout
import io.ktor.server.application.*
import io.ktor.server.auth.authenticate
import io.ktor.server.routing.routing
import rmc.application.auth.Authenticator
import rmc.application.usecases.advertisement.CreateAdvertisementUsecase
import rmc.application.usecases.advertisement.DeleteAdvertisementUsecase
import rmc.application.usecases.advertisement.GetAdvertisementUsecase
import rmc.application.usecases.advertisement.GetAvailableAdvertisementsUsecase
import rmc.application.usecases.advertisement.UpdateAdvertisementUsecase
import rmc.application.usecases.car.CreateCarUsecase
import rmc.application.usecases.car.DeleteCarUsecase
import rmc.application.usecases.car.GetCarUsecase
import rmc.application.usecases.car.GetPersonalCarsUsecase
import rmc.application.usecases.car.RecommendCarUsecase
import rmc.application.usecases.car.UpdateCarUsecase
import rmc.application.usecases.rental.ApproveRentalUsecase
import rmc.application.usecases.rental.CancelRentalUsecase
import rmc.application.usecases.rental.GetRentalUsecase
import rmc.application.usecases.rental.GetUserRentalsUsecase
import rmc.application.usecases.rental.RentAdvertisementUsecase
import rmc.application.usecases.rentaltrip.RegisterRentalTripUsecase
import rmc.application.usecases.user.ApproveRenterRightsUsecase
import rmc.application.usecases.user.CreateUserAddressUsecase
import rmc.application.usecases.user.GetAllOpenRenterRequestsUsecase
import rmc.application.usecases.user.GetUserUsecase
import rmc.application.usecases.user.LoginUsecase
import rmc.application.usecases.user.RequestRenterRightsUsecase
import rmc.application.usecases.user.SignupUsecase
import rmc.domain.factories.AddressFactory
import rmc.domain.factories.AdvertisementFactory
import rmc.domain.factories.CarFactory
import rmc.domain.factories.RentalFactory
import rmc.domain.factories.RentalTripFactory
import rmc.domain.factories.RenterRequestFactory
import rmc.domain.factories.UserFactory
import rmc.domain.repositories.AddressRepositoryInterface
import rmc.domain.repositories.AdvertisementRepositoryInterface
import rmc.domain.repositories.CarRepositoryInterface
import rmc.domain.repositories.RentalRepositoryInterface
import rmc.domain.repositories.RentalTripRepositoryInterface
import rmc.domain.repositories.RenterRequestRepositoryInterface
import rmc.domain.repositories.UserRepositoryInterface
import rmc.domain.validations.advertisement.AdvertisementAvailabilityValidator
import rmc.domain.validations.car.ExistingCarValidator
import rmc.domain.validations.rental.RentalAvailabilityValidator
import rmc.domain.validations.user.ExistingUserValidator
import rmc.infrastructure.auth.JwtTokenGenerator
import rmc.infrastructure.ollama.client.OllamaClient
import rmc.infrastructure.repositories.AddressRepository
import rmc.infrastructure.repositories.AdvertisementRepository
import rmc.infrastructure.repositories.CarRepository
import rmc.infrastructure.repositories.RentalRepository
import rmc.infrastructure.repositories.RentalTripRepository
import rmc.infrastructure.repositories.RenterRequestRepository
import rmc.infrastructure.repositories.UserRepository
import rmc.presentation.routes.advertisement.createAdvertisementRoute
import rmc.presentation.routes.advertisement.deleteAdvertisementRoute
import rmc.presentation.routes.advertisement.getAdvertisementRoute
import rmc.presentation.routes.advertisement.getAvailableAdvertisementsRoute
import rmc.presentation.routes.advertisement.updateAdvertisementRoute
import rmc.presentation.routes.car.createCarRoute
import rmc.presentation.routes.car.deleteCarRoute
import rmc.presentation.routes.car.getCarRoute
import rmc.presentation.routes.car.getPersonalCarsRoute
import rmc.presentation.routes.car.recommendCarRoute
import rmc.presentation.routes.car.updateCarRoute
import rmc.presentation.routes.rental.approveRentalRoute
import rmc.presentation.routes.rental.cancelRentalRoute
import rmc.presentation.routes.rental.getRentalRoute
import rmc.presentation.routes.rental.getUserRentalsRoute
import rmc.presentation.routes.rental.rentAdvertisementRoute
import rmc.presentation.routes.rentaltrip.registerRentalTripRoute
import rmc.presentation.routes.user.approveRenterRoute
import rmc.presentation.routes.user.createUserAddressRoute
import rmc.presentation.routes.user.getAllOpenRenterRequestsRoute
import rmc.presentation.routes.user.getUserRoute
import rmc.presentation.routes.user.requestRenterRoute
import rmc.presentation.routes.user.userLoginRoute
import rmc.presentation.routes.user.userSignupRoute

fun Application.configureRouting() {
    val dotenv =
        dotenv {
            directory = "backend"
            filename = ".env"
        }

    val addressRepository: AddressRepositoryInterface = AddressRepository()
    val userRepository: UserRepositoryInterface = UserRepository()
    val carRepository: CarRepositoryInterface = CarRepository()
    val advertisementRepository: AdvertisementRepositoryInterface = AdvertisementRepository()
    val rentalRepository: RentalRepositoryInterface = RentalRepository()
    val rentalTripRepository: RentalTripRepositoryInterface = RentalTripRepository()
    val renterRequestRepository: RenterRequestRepositoryInterface = RenterRequestRepository()

    val existingCarValidator = ExistingCarValidator(carRepository)
    val existingUserValidator = ExistingUserValidator(userRepository)
    val advertisementAvailabilityValidator = AdvertisementAvailabilityValidator(advertisementRepository)
    val rentalAvailabilityValidator = RentalAvailabilityValidator(rentalRepository)

    val advertisementFactory = AdvertisementFactory()
    val carFactory = CarFactory()
    val addressFactory = AddressFactory()
    val userFactory = UserFactory()
    val rentalFactory = RentalFactory()
    val rentalTripFactory = RentalTripFactory()
    val renterRequestFactory = RenterRequestFactory()

    val client =
        HttpClient(CIO) {
            install(HttpTimeout) {
                requestTimeoutMillis = 120_000 // 120 seconden
                connectTimeoutMillis = 30_000
                socketTimeoutMillis = 120_000
            }
        }

    val ollamaModel = dotenv["OLLAMA_MODEL"]
    val ollamaUrl = dotenv["OLLAMA_URL"]

    val ollama = OllamaClient(client, ollamaModel, ollamaUrl)

    val userLoginUsecase = LoginUsecase(userRepository)
    val userSignupUsecase = SignupUsecase(userRepository, existingUserValidator, userFactory)
    val createCarUsecase = CreateCarUsecase(carRepository, userRepository, existingCarValidator, carFactory)
    val updateCarUsecase = UpdateCarUsecase(carRepository, existingCarValidator, userRepository)
    val getCarUsecase = GetCarUsecase(carRepository)
    val getPersonalCarsUsecase = GetPersonalCarsUsecase(carRepository)
    val deleteCarUsecase = DeleteCarUsecase(carRepository, advertisementRepository, rentalRepository)
    val createAdvertisementUsecase =
        CreateAdvertisementUsecase(
            carRepository,
            addressRepository,
            advertisementRepository,
            advertisementAvailabilityValidator,
            advertisementFactory,
        )
    val getAdvertisementUsecase = GetAdvertisementUsecase(advertisementRepository, carRepository, addressRepository)
    val getAvailableAdvertisementsUsecase = GetAvailableAdvertisementsUsecase(advertisementRepository, carRepository, addressRepository)
    val rentAdvertisementUsecase =
        RentAdvertisementUsecase(rentalRepository, userRepository, advertisementRepository, rentalAvailabilityValidator, rentalFactory)
    val registerRentalTripUsecase = RegisterRentalTripUsecase(rentalTripRepository, rentalRepository, rentalTripFactory)
    val getRentalUsecase = GetRentalUsecase(rentalRepository, rentalTripRepository)
    val getUserRentalsUsecase = GetUserRentalsUsecase(rentalRepository, rentalTripRepository)
    val cancelRentalUsecase = CancelRentalUsecase(rentalRepository)
    val approveRentalUsecase = ApproveRentalUsecase(rentalRepository)
    val deleteAdvertisementUsecase = DeleteAdvertisementUsecase(advertisementRepository, carRepository, rentalRepository)
    val updateAdvertisementUsecase =
        UpdateAdvertisementUsecase(advertisementRepository, addressRepository, advertisementAvailabilityValidator)
    val recommendCarUsecase = RecommendCarUsecase(carRepository, advertisementRepository, ollama)
    val createUserAddressUsecase = CreateUserAddressUsecase(userRepository, addressRepository, addressFactory)
    val getUserUsecase = GetUserUsecase(userRepository)
    val requestRenterRightsUsecase = RequestRenterRightsUsecase(renterRequestRepository, userRepository, renterRequestFactory)
    val approveRenterRightsUsecase = ApproveRenterRightsUsecase(renterRequestRepository, userRepository)
    val getAllOpenRenterRequestsUsecase = GetAllOpenRenterRequestsUsecase(renterRequestRepository, userRepository)

    val jwtSecret = environment.config.property("jwt.secret").getString()
    val jwtAudience = environment.config.property("jwt.audience").getString()
    val jwtDomain = environment.config.property("jwt.domain").getString()

    val tokenGenerator = JwtTokenGenerator(jwtSecret, jwtAudience, jwtDomain)
    val authenticator = Authenticator(tokenGenerator)

    routing {
        userLoginRoute(userLoginUsecase, authenticator)
        userSignupRoute(userSignupUsecase)
        getAdvertisementRoute(getAdvertisementUsecase)
        getAvailableAdvertisementsRoute(getAvailableAdvertisementsUsecase)

        authenticate("myAuth") {
            createCarRoute(createCarUsecase)
            updateCarRoute(updateCarUsecase)
            getCarRoute(getCarUsecase)
            getPersonalCarsRoute(getPersonalCarsUsecase)
            recommendCarRoute(recommendCarUsecase)
            deleteCarRoute(deleteCarUsecase)
            createAdvertisementRoute(createAdvertisementUsecase)
            rentAdvertisementRoute(rentAdvertisementUsecase)
            registerRentalTripRoute(registerRentalTripUsecase)
            getRentalRoute(getRentalUsecase)
            getUserRentalsRoute(getUserRentalsUsecase)
            cancelRentalRoute(cancelRentalUsecase)
            approveRentalRoute(approveRentalUsecase)
            deleteAdvertisementRoute(deleteAdvertisementUsecase)
            updateAdvertisementRoute(updateAdvertisementUsecase)
            createUserAddressRoute(createUserAddressUsecase)
            getUserRoute(getUserUsecase)
            requestRenterRoute(requestRenterRightsUsecase)
            approveRenterRoute(approveRenterRightsUsecase)
            getAllOpenRenterRequestsRoute(getAllOpenRenterRequestsUsecase)
        }
    }
}
