plugins { id("com.android.library") }

android {
    namespace = "org.example.sdk"
    compileSdk = 34
    defaultConfig { minSdk = 24 }
}

dependencies { implementation("androidx.work:work-runtime:2.9.0") }
