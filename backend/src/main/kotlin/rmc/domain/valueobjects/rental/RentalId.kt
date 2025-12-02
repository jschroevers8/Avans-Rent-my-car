package rmc.domain.valueobjects.rental

@JvmInline
value class RentalId(
    val value: Int,
) {
    init {
        require(value > 0) { "RentalId must be a positive integer. Given: $value" }
    }

    override fun toString(): String = value.toString()
}
