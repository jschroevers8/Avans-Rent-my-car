package rmc.domain.valueobjects.car

@JvmInline
value class CarId(
    val value: Int,
) {
    init {
        require(value > 0) { "CarId must be a positive integer." }
    }

    override fun toString(): String = value.toString()
}
