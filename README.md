# Hurouf (حروف)

**A small, fast, offline Arabic + English keyboard for Android.** No internet access, no tracking, no ads.

**حروف: كيبورد أندرويد خفيف وسريع للعربي والإنجليزي، بدون إنترنت وبدون تتبّع.**

Hurouf is a **fork of [HeliBoard](https://github.com/HeliBorg/HeliBoard)** (itself a fork of OpenBoard and the AOSP keyboard).
It keeps HeliBoard's proven typing engine (suggestions, auto-correction, learning from your typing, text shortcuts) and replaces
the look, the layouts and the settings with something simpler. It is an independent project and is **not affiliated with or
endorsed by** HeliBoard, Apple, or any other keyboard vendor. It does not use any Apple assets (fonts, icons, emoji, names or logos).

> Status: early beta (`0.1.0-beta`). Used daily by its author, but not widely tested yet. Bug reports are welcome.

## Features
- **Arabic and English** layouts. Arabic rows: `ض ص ث ق ف غ ع ه خ ح ج` / `ش س ي ب ل ا ت ن م ك ة` / `ء ظ ط ذ د ز ر و ى`, with a tashkeel key (tap = tanween fatha, long press = fatha, damma, kasra, shadda, sukun, tanween damma / kasra).
- **Word suggestions, auto-correction, next-word prediction, learning from your typing** (stored on the device only). Bundled Arabic and English dictionaries.
- **Text shortcuts**: type an abbreviation, get the full text (Settings → Text shortcuts).
- Flat keys with small rounded corners, light and dark themes that follow the system, proportions based on the screen width.
- Number and symbol screens (Arabic and English) with the Saudi Riyal key.
- Emoji panel, clipboard history (and a clipboard button on the suggestion strip), language key (tap = switch language, long press = settings).
- Only a handful of settings (five sections plus a collapsed "Advanced"). The many other HeliBoard settings still exist in the code, but are hidden.
- Small: about 8 MB, arm64 only.

## Install
1. Download the APK from the [Releases](../../releases) page (arm64 phones, Android 5.0 or newer; check the SHA-256 in `SHA256SUMS`).
2. Open it, allow installing from your browser/file manager, install.
3. Open **Hurouf** and follow the setup screens (enable the keyboard, then select it).

## Privacy
Hurouf declares **no internet permission**. Nothing leaves the device. See [PRIVACY.md](PRIVACY.md).

## Known limitations
- **Banking apps may refuse to start while Hurouf is the active keyboard.** Apps protected by tools such as OneSpan only trust system keyboards (or keyboards whose signing certificate the bank has allow-listed). This cannot be fixed in the keyboard. Switch to your system keyboard before opening such apps.
- **The Saudi Riyal sign (U+20C1) is new** (Unicode 17). Many phones' fonts do not contain it yet, so apps may show an empty box. The key therefore shows the sign but types the word "ريال"; long-press the key for the sign, `ر.س` and `SAR`. The key itself is drawn with a bundled font (see [NOTICE.md](NOTICE.md)).
- No built-in voice typing (the toolbar microphone key switches to a system voice keyboard if one is installed).
- No gesture (swipe) typing: HeliBoard needs a proprietary library for that, which is not included and cannot be bundled.
- The Arabic dictionary is a large word list built from web text; its quality is "experimental" upstream.
- arm64 only (virtually all phones since 2017).

## Build from source
See [docs/BUILDING.md](docs/BUILDING.md). In short: JDK 17+, Android SDK (platform 37.0, build-tools 37.0.0), NDK 28.0.13004108, then `./gradlew assembleDebug`.

## Contributing
Issues and pull requests are welcome, see [CONTRIBUTING.md](CONTRIBUTING.md). Technical notes for developers: [docs/DEVELOPMENT_NOTES.md](docs/DEVELOPMENT_NOTES.md).

## How this project was made
Hurouf was developed by its maintainer together with an AI coding assistant (Claude Code). The maintainer defined the goals and
the design, tested every build on a real phone, and reviewed the results. The assistant wrote and modified most of the code, ran the
automated tests, and checked the keyboard visually on an Android emulator. Please keep this in mind if you contribute upstream:
HeliBoard's own policy asks contributors not to submit AI-generated pull requests, so changes from this fork are **not** sent upstream.

## License
GPL-3.0-only, see [LICENSE](LICENSE). The code derived from the Apache-2.0 AOSP Keyboard keeps its Apache-2.0 license ([LICENSE-Apache-2.0](LICENSE-Apache-2.0)).
Third-party credits and data licenses (dictionaries, fonts, libraries) are listed in [NOTICE.md](NOTICE.md). Changes made to HeliBoard are listed in [CHANGES.md](CHANGES.md).
The original HeliBoard README is kept as [UPSTREAM_README.md](UPSTREAM_README.md).
