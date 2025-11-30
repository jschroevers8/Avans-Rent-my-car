package rmc.domain.valueobjects.address

@JvmInline
value class AddressId(
    val value: Int,
) {
    init {
        require(value > 0) { "AddressId must be a positive integer." }
    }

    override fun toString(): String = value.toString()
}
