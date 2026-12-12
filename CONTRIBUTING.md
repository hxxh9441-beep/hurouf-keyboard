# Contributing to Hurouf

Thanks for helping. A few simple rules:

- **Bugs and ideas:** open an issue. For bugs, include the phone model, Android version, the app where it happens, and a screenshot of the whole screen if it is a visual problem.
- **Pull requests:** keep them small and focused. Explain what you tested (phone or emulator). Do not add network permissions, analytics or trackers.
- **Scope:** Hurouf is intentionally small (Arabic + English, few settings). Features that add many options will probably be declined.
- **Licenses:** contributions are accepted under GPL-3.0-only. Only add code, data or fonts whose license is compatible, and list them in `NOTICE.md`.
- **Upstream:** HeliBoard asks not to receive AI-generated pull requests. If you want to send something from here upstream, write it yourself and follow their rules.
- **Tests:** `./gradlew testDebugUnitTest` (see `docs/BUILDING.md`). The layout test `HuroufLayoutTest` checks the Arabic and English rows.
- **AI-assisted contributions** are fine here if you understand and can explain the change, and if you say so in the pull request.
