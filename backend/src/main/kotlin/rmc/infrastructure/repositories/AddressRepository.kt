package rmc.infrastructure.repositories

import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.selectAll
import org.jetbrains.exposed.sql.transactions.transaction
import rmc.domain.entities.AddressEntity
import rmc.domain.repositories.AddressRepositoryInterface
import rmc.domain.valueobjects.address.AddressId
import rmc.domain.valueobjects.user.UserId
import rmc.infrastructure.hydrators.hydrateAddressEntity
import rmc.infrastructure.tables.AddressTable
import rmc.infrastructure.tables.UserAddressTable

class AddressRepository : AddressRepositoryInterface {
    override fun findById(id: AddressId): AddressEntity? =
        transaction {
            AddressTable
                .selectAll()
                .where { AddressTable.id eq id.value }
                .map { it.hydrateAddressEntity() }
                .singleOrNull()
        }

    override fun save(address: AddressEntity): AddressEntity =
        transaction {
            if (address.id == null) {
                val id =
                    AddressTable.insert {
                        it[city] = address.city
                        it[street] = address.street
                        it[houseNumber] = address.houseNumber
                        it[subHouseNumber] = address.subHouseNumber
                        it[postalCode] = address.postalCode.value
                    } get AddressTable.id

                return@transaction address.copy(id = AddressId(id))
            }

            AddressTable.update({ AddressTable.id eq address.id.value }) {
                it[city] = address.city
                it[street] = address.street
                it[houseNumber] = address.houseNumber
                it[subHouseNumber] = address.subHouseNumber
                it[postalCode] = address.postalCode.value
            }

            address
        }

    override fun linkToUser(
        userId: UserId,
        addressId: AddressId,
    ) {
        transaction {
            UserAddressTable.insert { row ->
                row[UserAddressTable.userId] = userId.value
                row[UserAddressTable.addressId] = addressId.value
            }
        }
    }
}
