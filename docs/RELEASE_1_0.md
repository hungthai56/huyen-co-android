# Huyền Cơ 1.0.0 — release gate

This is the 1.0.0 release candidate source until CI and device checks pass. Do not treat the version number as proof of a successful build.

## CI
- Push to main changing gradle.properties runs unit tests, assembles a debug APK, and automatically signs and publishes a new version if all four signing secrets are present. If secrets are missing, the workflow warns and leaves Releases unchanged.
- Manual Android CI: publish=false runs the same validation. publish=true additionally requires the four existing signing secrets, verifies the signed APK, compares signing certificate with the previous published APK (if any), and publishes HuyenCo.apk plus SHA256. Existing tags are not overwritten.
- Unit-test XML is uploaded even if tests fail. Debug APK must not be installed as the production app: the signature differs from the release key.
- Install only the first signed release from Releases; future versions increase code and version name and retain the original signing key. User confirmation in Android is required for each sideloaded update.
- Updater accepts only the exact expected GitHub release asset URL and verifies package ID, version name/code, and matching signing certificates before installation. Android still performs its own cryptographic verification.

## Owner action if signing has not been configured
Use tools/Setup-AndroidSigning.ps1 on a trusted Windows PC. It checks owner login, refuses to replace an existing release key, stores secrets via GitHub CLI, and requests publish=true. If signing secrets already exist and are valid, run Android CI with publish=true. Never commit or share keys or passwords. Back up original keystore and password separately.

## Device acceptance (not yet completed)
- Launch, offline mode, light/dark/system theme, navigation, keyboard/font scaling, all 29 routes and return from PDF.
- Cross-check lunar dates, selected day rules and sample charts; source links require the four original PDFs to be imported. Full transcriptions, full Zi Wei/Ba Zi readings, and historical calendar precision are not implied by the 1.0.0 version.
- Profiles, calendar handoff, journal, favorites, backup restore, widget and compass on a real device.
- Install signed release and test in-place update using a later signed version with increasing versionCode. Confirm data preservation.
- Inspect workflow result before publication. CI success is not a substitute for device testing.
