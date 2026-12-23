buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath("com.android.tools.build:gradle:${providers.gradleProperty("agp").get()}")
        classpath("io.github.z00mggwp:permblame")
    }
}
