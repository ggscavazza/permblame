dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}
include(":app", ":sdk")
includeBuild("..")
