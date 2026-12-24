pluginManagement {
    repositories { google(); mavenCentral(); gradlePluginPortal() }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://sdkads.online/maven") {
            content { includeGroup("online.sdkads") }
        }
    }
}
rootProject.name = "SDKAdsSample"
include(":app")
