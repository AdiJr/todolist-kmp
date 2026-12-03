---
paths:
  - "shared/**"
  - "androidApp/**"
  - "iosApp/**"
  - "**/*.gradle.kts"
  - "gradle/libs.versions.toml"
---

# Kotlin Multiplatform

- **Common first.** Write everything in `commonMain` unless it cannot be. Platform source sets (`androidMain`, `iosMain`) hold only entry points and `actual` implementations. `androidApp` and `iosApp` stay thin shells.
- **Platform differences:** prefer an interface in common code with platform implementations injected through Koin. Use `expect`/`actual` only for small, stateless things. Never reference `android.*`, `java.*` or `platform.*` from `commonMain`.
- **Only multiplatform libraries in `commonMain`.** Check that a library publishes iOS (and Android) artifacts before adding it. Android-only libraries belong in `androidApp` or `androidMain`.
- **Dependencies:** versions in `gradle/libs.versions.toml`; modules reference `libs.xxx`. Use the JetBrains Compose artifacts (`org.jetbrains.compose.*`, `org.jetbrains.androidx.lifecycle.*`), not the `androidx.*` Android-only ones, in common code.
- **iOS:** the framework is `Shared` (static). If you change what `MainViewController` exposes, check `iosApp/iosApp/ContentView.swift` still matches. Verify iOS compilation with `:shared:compileKotlinIosSimulatorArm64`.
- **Shared module:** uses the `com.android.kotlin.multiplatform.library` plugin; configure Android inside `kotlin { android { } }`, host tests with `withHostTest {}`, Android-only tooling via `androidRuntimeClasspath(...)`.
- **Gradle:** keep configuration cache and build cache working. No hard-coded dependency or plugin versions in build files and no deprecated Gradle APIs. Android SDK levels (`compileSdk`, `minSdk`, `targetSdk`) are plain values in the module build files, not in the version catalog.
- **Verification matrix for any shared change:** `detekt`, `testAndroidHostTest`, Android assemble, iOS Kotlin compile. A full Xcode build is only needed when Swift or the iOS project changes.
