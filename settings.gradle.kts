pluginManagement {
    repositories {
        google() // <-- REMOVE the .content { ... } block
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Expense Co-Pilot"
include(":app")