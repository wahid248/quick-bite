// Suppress IntelliJ "Unstable API Usage" warnings on Gradle's @Incubating APIs below:
// the annotation means "may change in a future major release"; Gradle is wrapper-pinned.
@file:Suppress("UnstableApiUsage")

pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
    }
}

// Central dependency repositories for all projects.
// Modules must NOT declare their own repositories.
dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

rootProject.name = "quick-bite"

include(
        "backend:app",
        "backend:modules:restaurant"
)
