# Development notes

Where things are, and lessons learned while building Hurouf on top of HeliBoard. Read this before changing the layout, geometry or settings code.

## Map of the changes
| What | Where |
|---|---|
| Arabic letters | `app/src/main/assets/layouts/main/arabic.txt` |
| Number / symbol screens | `assets/layouts/symbols/symbols*.txt`, `assets/layouts/more_symbols/symbols_shifted*.txt` (simple format: one key per line, blank line = new row, `label\|text` = shown label and typed text) |
| Bottom row (123, globe, emoji, space, tashkeel, return) | `assets/layouts/functional/functional_keys.json` |
| Which layouts/subtypes exist | `app/src/main/res/xml/method.xml` |
| Key geometry (ratios of screen width) | `ResourceUtils.java` (`KEY_*` constants, `getDefaultKeyboardHeight`) and `KeyboardParams.readAttributes` |
| Key shapes, key preview | `res/drawable/btn_keyboard_*`, `keyboard_key_feedback_background_lxx_light_border.xml`, `KeyPreviewChoreographer.java` |
| Colors (light/dark) | `KeyboardTheme.kt` (THEME_LIGHT / THEME_DARK), `Colors.kt` (action key = function key) |
| Defaults (theme, hints, toolbar, subtypes, ...) | `latin/settings/Defaults.kt` |
| Settings structure | `settings/screens/MainSettingsScreen.kt`, `SimpleScreens.kt` (+ `SimpleSettings.keys` = the only settings found by search), `SettingsNavHost.kt` |
| Settings colors | `latin/utils/Theme.kt` |
| Setup wizard | `settings/WelcomeWizard.kt` |
| Riyal font | `KeyboardTypeface.kt`, `assets/fonts/riyal.ttf` |
| Insets refresh | `InputView.refreshWindowInsets`, called from `KeyboardSwitcher` and `LatinIME` |
| Pinned clipboard button | `SuggestionStripView.updatePinnedKeysVisibility`, `ToolbarUtils.kt` |

## Lessons learned
**Layouts**
- HeliBoard replaces the first row of the symbols screen with a number row when "number row in symbols" is on and the letters number row is off. Hurouf has explicit digit rows in the symbol layouts and the parser change is in `KeyboardParser.kt`.
- A layout file that starts with `[` is tried as JSON first and then falls back to the simple format (a harmless warning in the log).
- Long-press popups from the symbols layout are mapped to letters by row/column position; Hurouf disables symbol popups by default (`PopupKeysUtils.kt`).
- RTL: the first key in a layout file is the **left** key (iOS Arabic has `ض` on the left).
- Popup labels for Arabic diacritics use `U+25CC` (dotted circle) followed by the mark.

**Geometry**
- Heights and gaps are derived from the screen width only for phones in portrait (`useRatioGeometry`); landscape and tablets use the older resource-based sizes.
- The keyboard height in `getDefaultKeyboardHeight` and the row heights in `KeyboardParams` must agree, otherwise emoji/clipboard panels and letters jump when switching.

**Window insets (Android 15+)**
- Android draws the navigation buttons inside the keyboard window; the bottom inset is applied by the system and is not always applied again when the visible panel changes. Requesting insets again on every switch fixes the emoji panel overlapping the gesture bar.

**Crashes found only by running the app**
- `SuggestionStripView.updateKeys()` is called from the constructor before a property declared further down is initialized; code in `init` must not use later properties.

**Fonts**
- `U+20C1` (Saudi Riyal sign) is missing from most system fonts. Keys can use a bundled font, but text typed into other apps is shown with *their* font, so the key types the word instead.

**Banking apps**
- Apps protected by OneSpan App Shielding refuse to run when the active keyboard is not a system keyboard and its signing certificate is not on the bank's allow-list. Nothing in the keyboard can change that.

**Dictionaries**
- Dictionary files are loaded by name: `assets/dicts/main_<locale>.dict`. The English file is HeliBoard's legacy `main_en_us.dict` (OpenBoard word list); the Arabic one is the experimental Leipzig-based list.
- `ReadOnlyBinaryDictionary` needs the native library, so dictionary quality cannot be tested in plain JVM unit tests; test on a device or emulator.

## Testing without a phone
- An x86_64 emulator works without hardware acceleration (`emulator -no-accel -gpu swiftshader_indirect -no-window`), it is slow but good enough for screenshots (`adb exec-out screencap -p`) and logcat.
- Build with `-PextraAbis=x86_64`. Use `adb shell settings put global hide_error_dialogs 1` to stop System UI "not responding" dialogs.
- `adb shell ime enable/set org.hurouf.keyboard/helium314.keyboard.latin.LatinIME`; force-stopping the app (`am start -S`) makes Android fall back to the default keyboard, so re-run `ime set`.
- Android 15 images are too slow in software emulation to be useful (black screen, constant ANRs); the Android 11 image works.
- `adb shell uiautomator dump` shows what is typed into a text field.

## Upstream tests
`InputTest.kt` had a compile error against the current HeliBoard code (fixed). Tests that assume HeliBoard's other languages or layouts may fail because those were removed; adjust or delete them as needed.
