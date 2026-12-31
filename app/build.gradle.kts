plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}
android {
    namespace = "com.gomz.carlauncher"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.gomz.carlauncher"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0.0"
    }
}
dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("org.nanohttpd:nanohttpd:2.3.1")
}
