pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "android(intenciones implicitas)"
include(":app")
include(":app:ejercicio1")
include(":app:ejercicio2")
include(":app:ejercicio3")
include(":app:ejercicio4")
include(":app:ejercicio5")
include(":app:ejercicio6")
include(":app:ejercicio7")
include(":app:ejercicio8")
include(":app:ejercicio9")
include(":app:ejercicio10")
include(":app:ejercicio11")
include(":app:ejercicio12")
