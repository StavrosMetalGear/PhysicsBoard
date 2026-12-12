# Android build

The Android project is in `android/android-project`. It uses SDL 2.32.10, OpenGL ES 3, the Android NDK and the existing C++ board code. The debug build targets arm64-v8a devices such as a Pixel phone. Android support is experimental and must be tested on a device.

## Prerequisites

- Android Studio with Android SDK Platform 36, NDK 27.2.12479018 and CMake 3.22.1 installed through SDK Manager.
- JDK 17 or newer, Git, and internet access for the first build.
- For installation: an Android device with USB debugging enabled and the Android platform-tools (`adb`).

## Build and install

1. Open `android/android-project` in Android Studio and let Gradle sync. The first build downloads Gradle, native dependencies and potentially missing SDK components.
2. Select the `app` configuration and build a debug APK, or run it on a connected device.
3. From PowerShell, an alternative is `cd android/android-project` and `./gradlew.bat assembleDebug`. The APK is `app/build/outputs/apk/debug/app-debug.apk`.
4. Connect the phone with USB debugging enabled, approve the prompt on the phone, and use `adb devices` to confirm it is connected. Install with `adb install -r app/build/outputs/apk/debug/app-debug.apk`, or use Android Studio's Run button.

The native project can also be edited in Visual Studio, but APK packaging uses Gradle and the Android SDK. Moving the repository between drives does not require a Git commit or push; CMake build folders should be regenerated after moving it.

GitHub Actions verifies and uploads the ARM64 APK as the `PhysicsBoard-Android-arm64-debug` workflow artifact. Tagged releases include `PhysicsBoard-Android-arm64-debug.apk` alongside the desktop packages. The APK is debug-signed and is not a production release.

Touch is mapped to ImGui's mouse input; enter text in the Text field before tapping the board. Pinch gestures and a mobile-friendly layout are not yet verified. The TCP collaboration and WebSocket features also require on-device testing. Do not expose the unauthenticated collaboration servers to the public internet.
