plugins {
    id("com.android.application")
}

android {
    namespace = "it.andrella.ciao"
    compileSdk = 34

    defaultConfig {
        applicationId = "it.andrella.ciao"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
