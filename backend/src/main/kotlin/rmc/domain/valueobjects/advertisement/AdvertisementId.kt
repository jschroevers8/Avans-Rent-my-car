package rmc.domain.valueobjects.advertisement

@JvmInline
value class AdvertisementId(
    val value: Int,
) {
    init {
        require(value > 0) { "AdvertisementId must be a positive integer." }
    }

    override fun toString(): String = value.toString()
}
