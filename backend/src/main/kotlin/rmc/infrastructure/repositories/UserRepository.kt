package rmc.infrastructure.repositories

import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import rmc.domain.entities.AddressEntity
import rmc.domain.entities.UserEntity
import rmc.domain.repositories.UserRepositoryInterface
import rmc.domain.valueobjects.address.AddressId
import rmc.domain.valueobjects.address.PostalCode
import rmc.domain.valueobjects.user.Email
import rmc.domain.valueobjects.user.Password
import rmc.domain.valueobjects.user.PhoneNumber
import rmc.domain.valueobjects.user.UserId
import rmc.infrastructure.hydrators.hydrateUserEntity
import rmc.infrastructure.tables.AddressTable
import rmc.infrastructure.tables.RenterRequestTable
import rmc.infrastructure.tables.UserAddressTable
import rmc.infrastructure.tables.UserTable

class UserRepository : UserRepositoryInterface {
    override fun findByIdWithAddresses(userId: UserId): UserEntity? =
        transaction {
            val userRow =
                UserTable
                    .selectAll()
                    .where { UserTable.id eq userId.value }
                    .singleOrNull()
                    ?: return@transaction null

            val addresses =
                (UserAddressTable innerJoin AddressTable)
                    .selectAll()
                    .where { UserAddressTable.userId eq userId.value }
                    .map { row ->
                        AddressEntity(
                            id = AddressId(row[AddressTable.id]),
                            city = row[AddressTable.city],
                            street = row[AddressTable.street],
                            houseNumber = row[AddressTable.houseNumber],
                            subHouseNumber = row[AddressTable.subHouseNumber],
                            postalCode = PostalCode(row[AddressTable.postalCode]),
                        )
                    }

            val existing =
                RenterRequestTable
                    .selectAll()
                    .where { RenterRequestTable.userId eq userId.value }
                    .singleOrNull()

            UserEntity(
                id = UserId(userRow[UserTable.id]),
                userType = userRow[UserTable.userType],
                email = Email(userRow[UserTable.email]),
                password = Password.fromHashed(userRow[UserTable.password]),
                firstName = userRow[UserTable.firstName],
                lastName = userRow[UserTable.lastName],
                phone = PhoneNumber(userRow[UserTable.phone]),
                userPoints = userRow[UserTable.userPoints],
                addresses = addresses,
                renterRightsRequested = existing != null,
            )
        }

    override fun findById(id: UserId): UserEntity? =
        transaction {
            UserTable
                .selectAll()
                .where { UserTable.id eq id.value }
                .map { it.hydrateUserEntity() }
                .singleOrNull()
        }

    override fun findByEmail(email: String): UserEntity? =
        transaction {
            UserTable
                .selectAll()
                .where { UserTable.email eq email }
                .map { it.hydrateUserEntity() }
                .singleOrNull()
        }

    override fun save(user: UserEntity): UserEntity =
        transaction {
            if (user.id == null) {
                val id =
                    UserTable.insert {
                        it[userType] = user.userType
                        it[email] = user.email.toString()
                        it[password] = user.password.value
                        it[firstName] = user.firstName
                        it[lastName] = user.lastName
                        it[phone] = user.phone.toString()
                        it[userPoints] = user.userPoints
                    } get UserTable.id

                return@transaction user.copy(id = UserId(id))
            }

            UserTable.update({ UserTable.id eq user.id.value }) {
                it[userType] = user.userType
                it[email] = user.email.value
                it[password] = user.password.value
                it[firstName] = user.firstName
                it[lastName] = user.lastName
                it[phone] = user.phone.toString()
                it[userPoints] = user.userPoints
            }

            user
        }
}
