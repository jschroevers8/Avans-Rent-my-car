rootProject.name = "Avans-Rent-my-car"

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }

    pluginManagement {
        repositories {
            gradlePluginPortal()
            google() // This handles plugin *artifacts*
            mavenCentral()
        }
    }
}

include("backend")
include(":frontend")
