# Gomz Car Launcher

Experimental Android Auto projection app using an unofficial legacy projection SDK. The goal is to expose Gomz as a launcher entry in Android Auto and render Gomz's own in-car UI (not an external head-unit browser).

## Current prototype
- Android Auto projection service declaration (CATEGORY_PROJECTION / CATEGORY_PROJECTION_OEM).
- Dedicated in-car activity with an embedded WebView UI.
- Phone companion launcher activity.
- GitHub Actions debug APK workflow.

## Build
Requires JDK 17 and Android SDK platform 35. Run gradle assembleDebug, or use GitHub Actions → latest run → Artifacts.

## Important technical and safety notes
- This uses an unofficial, legacy Android Auto projection SDK. It is not a supported public API; Android Auto/Google Play Services updates may prevent discovery or launch.
- The SDK artifact is fetched from JitPack; the upstream SDK repository states that Google asked its original maintainer to take it down. Review the SDK provenance and licensing before redistribution.
- This is an experimental prototype, not a verified AutoTube replacement. A successful Gradle build does not prove that Android Auto will list or launch it.
- Video and browsing are parked/passenger-only. Do not watch or interact with video while driving.
- DRM services may block playback in embedded WebViews.
- Do not use the app while driving; stop safely before interacting with the phone or head unit.

## Testing
1. Install the debug APK on an Android phone.
2. Connect to Android Auto and check the launcher customization list.
3. If Gomz is absent, record Android Auto version, phone Android version, installer used, and logcat output.
4. Test only while parked. Some Android Auto versions require developer settings or an installer flow; behavior varies and is not guaranteed.
