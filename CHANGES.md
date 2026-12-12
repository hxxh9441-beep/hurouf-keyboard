# Changes made to HeliBoard

This file is the modification notice required by GPL-3.0 §5(a).

**Base:** HeliBoard 4.3-beta1, upstream commit `2d9869b` (2026-11-04), https://github.com/HeliBorg/HeliBoard.
**Modified by:** the Hurouf project, from 2026-11-07. Changes are tracked in this repository's git history; the main ones are:

## Branding and packaging
- Renamed to Hurouf, application id `org.hurouf.keyboard`, new launcher icon (original work), new setup wizard design.
- Removed HeliBoard's icon art, store metadata (fastlane), funding file, issue templates, release script and policy files.
- Release signing configuration read from a file outside the repository; arm64-v8a only; only Arabic and English UI languages; version `0.1.0-beta`.
- `READ_CONTACTS` permission removed.

## Languages, dictionaries and layouts
- Only the Arabic and English subtypes, layouts and dictionaries are kept (others removed). Arabic dictionary added; English (US) kept.
- New Arabic layout, new number and symbol screens (Arabic and English) with explicit digit rows, Saudi Riyal key (shows U+20C1, types "ريال", sign in long press).
- New functional (bottom) row: 123, globe, emoji, space, tashkeel key (Arabic only), return. D-pad and numpad keys removed.
- Tashkeel key with a reduced diacritics popup; symbols are no longer offered in letter popups.

## Look
- Flat rounded keys (5 dp), key geometry as ratios of the screen width (phones, portrait), light and dark themes only with neutral colors, return key styled as a function key.
- Key preview as a bubble the width of the key; space bar shows "مسافة" / "space".
- Settings reduced to five sections plus a collapsed "Advanced" section, Arabic descriptions, keyboard colors and dividers.

## Behavior
- Globe key: tap switches Arabic/English directly, long press opens Hurouf settings.
- Suggestions are shown even when an app asks for none (except in password fields).
- Clipboard button pinned at the end of the suggestion strip (visible when the strip is empty or shows a recent clipboard item); no arrow keys in the clipboard toolbar.
- Window insets are requested again whenever the visible panel changes (fixes the bottom row overlapping the system navigation bar after switching to emoji).
- Gesture-typing library UI and the gesture-data screens are hidden.

## Tests
- Added `HuroufLayoutTest`; fixed a compile error in the upstream `InputTest`.
