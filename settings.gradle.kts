pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAILON_WARNING_RESOLUTIONS_MODE.set(RepositoriesMode.PREFER_SETTINGS))
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Aura-TV-Cinema"
include(":app")
