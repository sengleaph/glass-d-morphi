# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run Commands

```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Install on connected device
./gradlew installDebug

# Run unit tests (JVM)
./gradlew test

# Run instrumented tests (requires device/emulator)
./gradlew connectedAndroidTest

# Run a single unit test class
./gradlew test --tests "com.sifu.myglasssi.ExampleUnitTest"

# Lint
./gradlew lint

# Clean build
./gradlew clean assembleDebug
```

## Architecture & Structure

**Single-module, single-activity Jetpack Compose app.**

- `MainActivity.kt` — sole Activity; sets up edge-to-edge display and hosts the Compose UI tree via `setContent { MyGlassSiTheme { ... } }`
- `ui/theme/` — Material 3 theme (colors, typography, light/dark scheme, dynamic color on API 31+)

There is no navigation component, ViewModel, Repository, or data layer yet — the project is a starter template ready to be expanded.

## Key Configuration

- **Min SDK:** 24 (Android 7.0) — target SDK: 36
- **Language:** Kotlin 2.0.21, JVM target 11
- **UI framework:** Jetpack Compose (BOM 2024.09.00) + Material 3
- **Dependency versions:** centrally managed in `gradle/libs.versions.toml`
- **Build scripts:** Kotlin DSL (`.kts` files throughout)
- Release builds have `minifyEnabled = false` — enable and configure ProGuard in `app/proguard-rules.pro` before shipping

## Liquid Glass / Visual Effects Notes

The project is intended to explore glass/blur effects on Android. Key platform constraints:

- **API 31+ (Android 12+):** `RenderEffect.createBlurEffect`, `Window.setBackgroundBlurRadius`
- **API 30 (Android 11):** Use `RenderScript` (deprecated but functional) — `ScriptIntrinsicBlur`
- **Real-time background capture:** Use `PixelCopy` (API 26+) to capture what's behind a view
- RenderScript requires `renderscriptTargetApi` and `renderscriptSupportModeEnabled true` in the app `build.gradle.kts` if targeting API 30