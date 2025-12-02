package rmc.domain.valueobjects.user

@JvmInline
value class Owner(
    val userId: UserId,
) {
    fun isOwner(user: UserId): Boolean = this.userId == user
}
