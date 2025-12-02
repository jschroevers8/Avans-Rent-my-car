package rmc.domain.valueobjects.user

@JvmInline
value class UserId(
    val value: Int,
) {
    init {
        require(value > 0) { "UserId must be a positive integer. Given: $value" }
    }

    override fun toString(): String = value.toString()
}
