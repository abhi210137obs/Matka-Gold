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
        google()
        mavenCentral()

        // REQUIRED for GitHub libraries
        maven { url = uri("https://jitpack.io") }

        // Only for Cashfree SDK
//        maven { url = uri("https://maven.cashfree.com/release") }
    }
}

rootProject.name = "KALYAN 4D - ONLINE MATKA PLAY"
include(":app")
