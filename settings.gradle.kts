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

rootProject.name = "Marinoiu_Alexandra_ActivitateDAM2026"
include(":app")
include(":app:laborator2")
include(":app:seminar4")
include(":app:seminar4_exercitii_individuale")
include(":app:exercitii_extra1")
include(":app:recap1")
include(":app:aplicatieautomobil")
include(":app:pentrutest1")
include(":app:pentrutest2")
include(":app:seminar8")
include(":app:seminar9")
include(":app:seminar10")
