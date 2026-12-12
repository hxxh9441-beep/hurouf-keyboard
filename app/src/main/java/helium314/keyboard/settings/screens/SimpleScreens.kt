// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.settings.screens

import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import helium314.keyboard.latin.R
import helium314.keyboard.latin.settings.Defaults
import helium314.keyboard.latin.settings.Settings
import helium314.keyboard.latin.utils.Log
import helium314.keyboard.latin.utils.ToolbarMode
import helium314.keyboard.latin.utils.getActivity
import helium314.keyboard.latin.utils.prefs
import helium314.keyboard.settings.SearchSettingsScreen
import helium314.keyboard.settings.SettingsActivity
import helium314.keyboard.settings.SettingsWithoutKey

/**
 * Hurouf: the small set of settings that are visible in the UI.
 * All other settings (and their code) are still there, but not reachable (and not found by search).
 */
object SimpleSettings {
    val keys: Set<String> = setOf(
        // typing & suggestions
        Settings.PREF_AUTO_CORRECTION, Settings.PREF_AUTO_CAP, Settings.PREF_KEY_USE_DOUBLE_SPACE_PERIOD,
        Settings.PREF_BLOCK_POTENTIALLY_OFFENSIVE, Settings.PREF_SHOW_SUGGESTIONS, Settings.PREF_ALWAYS_SHOW_SUGGESTIONS, Settings.PREF_KEY_USE_PERSONALIZED_DICTS,
        Settings.PREF_BIGRAM_PREDICTIONS, Settings.PREF_SHOW_NUMBER_ROW, Settings.PREF_POPUP_ON,
        Settings.PREF_VIBRATE_ON, Settings.PREF_SOUND_ON,
        // shortcuts
        Settings.PREF_AUTOCORRECT_SHORTCUTS, SettingsWithoutKey.EDIT_PERSONAL_DICTIONARY,
        // appearance
        Settings.PREF_THEME_DAY_NIGHT, Settings.PREF_THEME_COLORS, Settings.PREF_THEME_COLORS_NIGHT,
        Settings.PREF_KEYBOARD_HEIGHT_SCALE_PREFIX, Settings.PREF_VIBRATION_DURATION_SETTINGS,
        // clipboard
        Settings.PREF_ENABLE_CLIPBOARD_HISTORY, Settings.PREF_CLIPBOARD_HISTORY_RETENTION_TIME,
        Settings.PREF_CLIPBOARD_HISTORY_PINNED_FIRST, Settings.PREF_SUGGEST_CLIPBOARD_CONTENT, Settings.PREF_TOOLBAR_MODE,
        // advanced
        Settings.PREF_ALWAYS_INCOGNITO_MODE, Settings.PREF_KEY_LONGPRESS_TIMEOUT, SettingsWithoutKey.BACKUP_RESTORE,
    )
}

@Composable
private fun RecomposeOnPrefChange() {
    val b = (LocalContext.current.getActivity() as? SettingsActivity)?.prefChanged?.collectAsState()
    if ((b?.value ?: 0) < 0)
        Log.v("irrelevant", "stupid way to trigger recomposition on preference change")
}

@Composable
fun TypingScreen(onClickBack: () -> Unit) {
    val prefs = LocalContext.current.prefs()
    RecomposeOnPrefChange()
    val suggestionsVisible = Settings.readToolbarMode(prefs).let { it == ToolbarMode.SUGGESTION_STRIP || it == ToolbarMode.EXPANDABLE }
    val items = listOf(
        R.string.settings_category_correction,
        Settings.PREF_AUTO_CORRECTION,
        Settings.PREF_AUTO_CAP,
        Settings.PREF_KEY_USE_DOUBLE_SPACE_PERIOD,
        Settings.PREF_BLOCK_POTENTIALLY_OFFENSIVE,
        R.string.settings_category_suggestions,
        if (suggestionsVisible) Settings.PREF_SHOW_SUGGESTIONS else null,
        if (suggestionsVisible) Settings.PREF_ALWAYS_SHOW_SUGGESTIONS else null,
        Settings.PREF_KEY_USE_PERSONALIZED_DICTS,
        Settings.PREF_BIGRAM_PREDICTIONS,
        R.string.settings_category_input,
        Settings.PREF_SHOW_NUMBER_ROW,
        Settings.PREF_POPUP_ON,
        Settings.PREF_SOUND_ON,
    )
    SearchSettingsScreen(
        onClickBack = onClickBack,
        title = stringResource(R.string.hurouf_screen_typing),
        settings = items
    )
}

@Composable
fun ShortcutsScreen(onClickBack: () -> Unit) {
    RecomposeOnPrefChange()
    val items = listOf(
        SettingsWithoutKey.EDIT_PERSONAL_DICTIONARY,
        Settings.PREF_AUTOCORRECT_SHORTCUTS,
    )
    SearchSettingsScreen(
        onClickBack = onClickBack,
        title = stringResource(R.string.hurouf_screen_shortcuts),
        settings = items
    )
}

@Composable
fun ClipboardScreen(onClickBack: () -> Unit) {
    val prefs = LocalContext.current.prefs()
    RecomposeOnPrefChange()
    val enabled = prefs.getBoolean(Settings.PREF_ENABLE_CLIPBOARD_HISTORY, Defaults.PREF_ENABLE_CLIPBOARD_HISTORY)
    val items = listOf(
        Settings.PREF_ENABLE_CLIPBOARD_HISTORY,
        if (enabled) Settings.PREF_CLIPBOARD_HISTORY_RETENTION_TIME else null,
        if (enabled) Settings.PREF_CLIPBOARD_HISTORY_PINNED_FIRST else null,
        Settings.PREF_SUGGEST_CLIPBOARD_CONTENT,
        Settings.PREF_TOOLBAR_MODE,
    )
    SearchSettingsScreen(
        onClickBack = onClickBack,
        title = stringResource(R.string.hurouf_screen_clipboard),
        settings = items
    )
}
