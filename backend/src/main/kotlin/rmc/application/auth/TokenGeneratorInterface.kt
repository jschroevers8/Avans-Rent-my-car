package rmc.application.auth

import rmc.domain.valueobjects.user.UserId

interface TokenGeneratorInterface {
    fun generate(userId: UserId): String
}
