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
  versionCode = 3
  versionName = "0.3.0"
 }
}
dependencies {
 implementation("androidx.core:core-ktx:1.15.0")
 implementation("androidx.webkit:webkit:1.12.1")
 // Use the maintained public fork whose reserved ID resources are valid AAPT XML.
 // This remains an unofficial/legacy Android Auto projection API.
 implementation("com.github.Ronelg:aauto-sdk:master-SNAPSHOT")
}
