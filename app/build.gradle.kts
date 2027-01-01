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
  versionCode = 5
  versionName = "0.5.0"
 }
 compileOptions {
  sourceCompatibility = JavaVersion.VERSION_17
  targetCompatibility = JavaVersion.VERSION_17
 }
 kotlinOptions {
  jvmTarget = "17"
 }
}
dependencies {
 implementation("androidx.core:core-ktx:1.15.0")
 implementation("androidx.webkit:webkit:1.12.1")
 implementation(files("libs/aauto-sdk-v4.7-patched.aar"))
}
