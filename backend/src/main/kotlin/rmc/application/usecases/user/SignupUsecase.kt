package rmc.application.usecases.user

import rmc.domain.entities.AddressEntity
import rmc.domain.entities.UserEntity
import rmc.domain.repositories.UserRepositoryInterface
import rmc.domain.validations.user.ExistingUserValidator
import rmc.domain.valueobjects.address.PostalCode
import rmc.domain.valueobjects.user.Email
import rmc.domain.valueobjects.user.Password
import rmc.domain.valueobjects.user.PhoneNumber
import rmc.presentation.dto.user.CreateUser

class SignupUsecase(
    private val userRepository: UserRepositoryInterface,
    private val existingUserValidator: ExistingUserValidator,
) {
    operator fun invoke(userRequest: CreateUser): UserEntity {
        existingUserValidator(userRequest.email)

        return userRepository.save(createUserEntity(userRequest))
    }

    private fun createUserEntity(request: CreateUser) =
        UserEntity(
            userType = request.userType,
            address =
                with(request.address) {
                    AddressEntity(
                        city = city,
                        street = street,
                        houseNumber = houseNumber,
                        subHouseNumber = subHouseNumber,
                        postalCode = PostalCode(postalCode),
                    )
                },
            email = Email(request.email),
            password = Password.create(request.password),
            firstName = request.firstName,
            lastName = request.lastName,
            phone = PhoneNumber(request.phone),
            userPoints = request.userPoints,
        )
}
