plugins {
 id("com.android.application")
 id("org.jetbrains.kotlin.android")
}
android {
 namespace = "com.gomz.carlauncher"
 compileSdk = 35
 defaultConfig {
  applicationId = "com.gomz.carlauncher"
  minSdk = 29
  targetSdk = 34
  versionCode = 4
  versionName = "0.4.0"
 }
}
dependencies {
 implementation("androidx.core:core-ktx:1.15.0")
 implementation("androidx.webkit:webkit:1.12.1")
 // Patched local AAR is downloaded and sanitized by the CI workflow.
 implementation(files("libs/aauto-sdk-v4.7-patched.aar"))
}
