# Building Hurouf

## Requirements
- JDK 17 or newer (tested with 21)
- Android SDK: platform `android-37.0`, build-tools `37.0.0`, platform-tools
- Android NDK `28.0.13004108` (the keyboard engine has a native part)
- About 4 GB of disk space; the first build takes 10 to 25 minutes (native code), later ones 1 to 3 minutes.

Install the SDK parts with `sdkmanager`:
```
sdkmanager "platform-tools" "platforms;android-37.0" "build-tools;37.0.0" "ndk;28.0.13004108"
```

## Debug build
```
echo "sdk.dir=$HOME/Android/sdk" > local.properties     # adjust the path (local.properties is git-ignored)
./gradlew assembleDebug
# app/build/outputs/apk/debug/Hurouf_0.1.0-beta-debug.apk  (application id org.hurouf.keyboard.debug)
```

## Release build (signed)
Create a keystore **outside** the repository and never commit it:
```
keytool -genkeypair -keystore hurouf-release.jks -alias hurouf -keyalg RSA -keysize 4096 -validity 10000
```
Put this in `../keystore/keystore.properties` (relative to the repository root; that folder is outside the repo):
```
storeFile=/absolute/path/to/hurouf-release.jks
storePassword=...
keyAlias=hurouf
keyPassword=...
```
Then `./gradlew assembleRelease`. If the file does not exist the release APK is built unsigned.
Keep a **backup of the keystore and its passwords in a safe second place**: if you lose them you can no longer publish updates that install over existing installs.

Verify the result:
```
apksigner verify --print-certs app/build/outputs/apk/release/Hurouf_0.1.0-beta-release.apk
```

## Emulator builds (x86_64)
The APK contains arm64 code only. To test on an x86_64 emulator add the extra ABI:
`./gradlew -PextraAbis=x86_64 assembleRelease` (use for testing only, do not publish that APK).

## Tests
```
./gradlew testDebugUnitTest                                  # everything
./gradlew testDebugUnitTest --tests 'helium314.keyboard.HuroufLayoutTest'   # Arabic/English rows, number and symbol screens
```
`HuroufLayoutTest` prints every row (`HUROUF ...` lines, use `-i`) so you can compare layouts without a phone.
Some inherited upstream tests may depend on HeliBoard's removed languages; see `docs/DEVELOPMENT_NOTES.md`.

## Releasing a version
1. Update `versionName` and increase `versionCode` in `app/build.gradle.kts` (the code must always grow, otherwise Android refuses the update).
2. Update `CHANGES.md`.
3. Build, sign, verify, write `SHA256SUMS`, tag (`git tag v0.1.0-beta`), publish the APK as a GitHub release.
