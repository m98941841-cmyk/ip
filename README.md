# iOS 27 iPhone Launcher for Android

A complete, ultra-fluid iOS 27 iPhone Launcher for Android 7.0+ (minSdk 24) built with **Kotlin** and **Jetpack Compose**.

## Features
- **Dynamic Island / iPhone Notch**: Interactive notch with camera sensor cut-out, live music visualizer wave, HD call status, and green privacy indicator dot.
- **iOS Control Center**: Includes connectivity pod, volume & brightness vertical sliders, QR/Barcode Scanner, Low Power Mode, Dark Mode, Flashlight, Calculator, Camera, Screen Recording, and Timer.
- **iOS Settings App**: Full Apple ID header, Wi-Fi, Bluetooth, Display & Brightness, Wallpaper picker, Battery Health & **Dynamic Charge Cycle Counter** (increments every time charger connects), About iPhone 17 Pro Max, and Apps Manager.
- **iOS Lock Screen & Always-On Display (AOD)**: Depth effect clock typography, date bar, under-clock widgets, quick torch & camera launch buttons, and "Swipe up to unlock" bar.
- **iOS Notification Center**: Translucent sliding notification cards with app badges and "Clear All".
- **iOS 3D / Haptic Touch Context Menu**: Long-press app icons for popup menu options ("Edit Home Screen", "Share App", "App Information", "Remove App").
- **iOS AssistiveTouch**: Floating translucent button expanding into classic circular navigation menu (Home, Control Center, Notifications, Lock Screen, Siri).
- **iOS Siri Rainbow Glow Bar**: Animated glowing gradient Siri bar at the bottom.
- **iOS Bottom Swipe Gestures & App Switcher**: Quick swipe up to go home, swipe up & hold to reveal Recent Apps carousel with swipe-up card dismissal.
- **Permanent Default Home Launcher**: 1-tap option in Settings to lock iOS 27 Launcher as the permanent default home screen.

## Automated CI/CD APK Build on GitHub
This repository contains a GitHub Actions workflow (`.github/workflows/android_build.yml`). 
On every commit or push, GitHub automatically compiles the Android APK and provides a downloadable `iOS27-Launcher-Debug-APK` artifact!
