# Privacy

Hurouf is an offline keyboard.

- **No internet permission.** The app cannot connect to the internet. There is no analytics, no crash reporting, no advertising, no account.
- **Typing stays on the device.** Learned words and your personal dictionary are stored locally (in the app's own storage and in Android's user dictionary).
- **Permissions requested** (see `app/src/main/AndroidManifest.xml`): `READ_USER_DICTIONARY` and `WRITE_USER_DICTIONARY` (personal dictionary and text shortcuts), `VIBRATE` (key vibration), `RECEIVE_BOOT_COMPLETED` (inherited from HeliBoard; after a reboot it only decides whether the launcher icon should be shown).
- The contacts permission of HeliBoard was removed.
- Like any keyboard, Hurouf sees what you type while it is the active keyboard. It does not store or send anything except what you save yourself (clipboard history is optional and local; password fields are never learned).
- Incognito mode (Settings → Advanced → Backup & privacy) stops learning entirely.
- Some inherited code paths (for example the dormant gesture-data feature of HeliBoard) are hidden in this build and cannot send data anywhere.

If you find a privacy problem, please open an issue.
