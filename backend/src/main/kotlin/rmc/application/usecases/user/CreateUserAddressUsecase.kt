package rmc.application.usecases.user

import rmc.application.exceptions.UserNotFoundException
import rmc.domain.entities.AddressEntity
import rmc.domain.factories.AddressFactory
import rmc.domain.repositories.AddressRepositoryInterface
import rmc.domain.repositories.UserRepositoryInterface
import rmc.domain.valueobjects.user.UserId
import rmc.presentation.dto.address.CreateAddressRequest

class CreateUserAddressUsecase(
    private val userRepository: UserRepositoryInterface,
    private val addressRepository: AddressRepositoryInterface,
    private val addressFactory: AddressFactory,
) {
    operator fun invoke(
        request: CreateAddressRequest,
        userId: Int,
    ): AddressEntity {
        val user =
            userRepository.findById(UserId(userId))
                ?: throw UserNotFoundException("User with id $userId not found")

        val address =
            addressFactory.create(
                city = request.city,
                street = request.street,
                houseNumber = request.houseNumber,
                subHouseNumber = request.subHouseNumber,
                postalCode = request.postalCode,
            )

        val saved = addressRepository.save(address)

        addressRepository.linkToUser(
            userId = user.id!!,
            addressId = saved.id!!,
        )

        return saved
    }
}
