pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        maven("https://maven.tapsell.ir")
        google()
        mavenCentral()
    }
}
rootProject.name = "MajestiDash"
include(":app")
