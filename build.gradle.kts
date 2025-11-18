plugins {
    // Ktor
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.ktor) apply false
    alias(libs.plugins.ktlint) apply false
    kotlin("plugin.serialization") version "2.0.0" apply false

    // Jetpack Compose + Android
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false
}

subprojects {
    apply(plugin = "org.jlleitschuh.gradle.ktlint")
}
