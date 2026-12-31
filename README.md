# Gomz Car Launcher

Android screen-projection MVP using Android MediaProjection and a local MJPEG web stream.

## Requirements
- Android Studio (JDK 17)
- Android 8.0+ (API 26+)
- Phone and head unit/browser on the same reachable local network

## Build
Open this project in Android Studio and run the app, or use:
`gradle assembleDebug`

GitHub Actions builds a debug APK on every push to `main` and on manual workflow dispatch. Download it from **Actions → latest workflow run → Artifacts**.

## Use
1. Install and open Gomz Car Launcher on the phone.
2. Tap **MULAI PROJECTION** and approve Android's screen-capture prompt.
3. Connect the phone and head unit to the same Wi-Fi/LAN.
4. Open the displayed `http://PHONE_IP:8080` address in the head-unit browser.
5. Tap **STOP PROJECTION** or stop it from the persistent notification.

## Important limitations
- This is a browser-based screen stream, **not a native Android Auto app** and does not inject arbitrary apps into Android Auto.
- Android Auto does not generally allow arbitrary screen mirroring/apps in its interface.
- The head unit must have a browser and be able to reach the phone's local IP. Some wireless Android Auto setups isolate devices or route Wi-Fi in a way that prevents this.
- DRM-protected video (for example some streaming services) may appear black or be blocked by Android.
- Screen capture requires explicit user consent every session.
- Use only while safely parked; do not watch video while driving.
- MVP quality and compatibility vary by phone, Android version, Wi-Fi, and head unit.
