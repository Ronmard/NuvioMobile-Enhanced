# NuvioMobile-Enhanced (`personal` branch)

This repository is a personal fork of NuvioMobile. The `personal` branch is the default branch and adds AetherEngine as the primary iOS playback engine alongside MPVKit. Upstream tracking stays on the `enhanced` branch.

## iOS AetherEngine Architecture

- **Wrapper package**: `iosApp/NuvioAetherKit/Package.swift` wraps `https://github.com/superuser404notfound/AetherEngine` in a dynamic framework (`NuvioAetherKit`) so its FFmpeg symbols stay isolated from `MPVKit`.
- **Version source of truth**: `iosApp/iosApp.xcodeproj/project.xcworkspace/xcshareddata/swiftpm/Package.resolved` records the exact resolved AetherEngine version (pin identity `aetherengine`).
- **Build-time version sync**: `GenerateRuntimeConfigsTask` in `composeApp/build.gradle.kts` reads `Package.resolved` (falling back to the short revision if pinned by commit, or `""` when absent) and emits `com.nuvio.app.core.build.AetherEngineConfig.VERSION`.
- **Settings attribution**: `composeApp/src/commonMain/kotlin/com/nuvio/app/features/settings/LicensesAttributionsPage.kt` and `SettingsSearch.kt` display and index `AetherEngine <VERSION>` above MPVKit under **Playback License** on iOS builds using `AetherEngineConfig.VERSION`.

## AetherEngine Upgrade Checklist

Whenever upgrading AetherEngine on the `personal` branch:

1. **Commit both SwiftPM files**: Update the version range in `iosApp/NuvioAetherKit/Package.swift` as needed, resolve packages in Xcode, and commit both `Package.swift` and `iosApp/iosApp.xcodeproj/project.xcworkspace/xcshareddata/swiftpm/Package.resolved`.
2. **Verify automatic Settings version sync**: Confirm `GenerateRuntimeConfigsTask` emits the new version in `AetherEngineConfig.VERSION` and that **Settings -> Licenses & Attribution -> Playback License** displays `AetherEngine <new-version>` (run `:composeApp:testAndroidHostTest --tests "com.nuvio.app.features.settings.LicensesAttributionsTest"`).
3. **Check upstream license terms**: Review `https://github.com/superuser404notfound/AetherEngine` (`LICENSE`) for any licensing or exception wording changes and update `settings_licenses_attributions_aetherengine_license` in `composeApp/src/commonMain/composeResources/values/strings.xml` if needed.
4. **Update the LLM wiki**: Record the new AetherEngine version and any behavior or API changes in `obisidian-llm-wiki` (`Wiki/Projects/nuvio-media-fork.md`).
