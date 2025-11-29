package rmc.domain.valueobjects.car

@JvmInline
value class ModelYear(
    val value: String,
) {
    init {
        require(value.matches(Regex("^[0-9]{4}$"))) { "Model year must be a 4-digit number" }
        require(value.toInt() in 1900..2100) { "Model year must be between 1900 and 2100" }
    }

    override fun toString(): String = value
}
