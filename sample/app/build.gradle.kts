plugins {
    id("com.android.application")
    id("io.github.z00mggwp.permblame")
}

android {
    namespace = "org.example.app"
    compileSdk = 34
    defaultConfig {
        minSdk = 24
        targetSdk = 34
    }
}

dependencies {
    implementation(project(":sdk"))
    implementation("com.google.android.gms:play-services-ads:23.0.0")
    // What an update of a library may bring
    if (providers.gradleProperty("camera").isPresent) implementation("com.journeyapps:zxing-android-embedded:4.3.0")
}
