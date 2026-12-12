// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard

import helium314.keyboard.keyboard.KeyboardElement
import helium314.keyboard.keyboard.KeyboardLayoutSet
import helium314.keyboard.latin.LatinIME
import helium314.keyboard.latin.RichInputMethodSubtype
import helium314.keyboard.latin.common.LocaleUtils.constructLocale
import helium314.keyboard.latin.utils.SubtypeSettings
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowLog
import kotlin.test.Test
import kotlin.test.assertEquals

/** Checks the rows of the Hurouf Arabic / English keyboards (letters, numbers, more symbols). */
@RunWith(RobolectricTestRunner::class)
@Config(shadows = [ShadowInputMethodManager2::class, ShadowProximityInfo::class])
class HuroufLayoutTest {
    private val latinIME = Robolectric.setupService(LatinIME::class.java)

    init {
        ShadowLog.setupLogging()
        ShadowLog.stream = System.out
    }

    private fun rows(language: String, element: KeyboardElement): List<List<String>> {
        val subtype = SubtypeSettings.getResourceSubtypesForLocale(language.replace("en", "en_US").constructLocale()).first()
        val set = KeyboardLayoutSet.Builder(latinIME, null, null)
            .setSubtype(RichInputMethodSubtype.get(subtype))
            .setKeyboardGeometry(1080, 700)
            .disableTouchPositionCorrectionData()
            .build()
        val keyboard = set.getKeyboard(element)
        return keyboard.sortedKeys.groupBy { it.y }.toSortedMap().values.map { row ->
            row.sortedBy { it.x }.map { (it.label ?: "<code ${it.code}>") + (if (it.outputText != null) "[${it.outputText}]" else "") }
        }
    }

    private fun dump(name: String, rows: List<List<String>>) = rows.forEachIndexed { i, r -> println("HUROUF $name row$i: ${r.joinToString(" ")}") }

    @Test fun arabicLetters() {
        val r = rows("ar", KeyboardElement.ALPHABET)
        dump("ar-letters", r)
        assertEquals("ض ص ث ق ف غ ع ه خ ح ج".split(" "), r[0])
        assertEquals("ش س ي ب ل ا ت ن م ك ة".split(" "), r[1])
        assertEquals("ء ظ ط ذ د ز ر و ى".split(" "), r[2].filter { it.length == 1 && it[0] in 'ء'..'ي' })
    }

    @Test fun arabicSymbols() {
        dump("ar-symbols", rows("ar", KeyboardElement.SYMBOLS))
        dump("ar-more-symbols", rows("ar", KeyboardElement.SYMBOLS_SHIFTED))
    }

    @Test fun englishLayouts() {
        val letters = rows("en", KeyboardElement.ALPHABET)
        dump("en-letters", letters)
        assertEquals("q w e r t y u i o p".split(" "), letters[0])
        dump("en-symbols", rows("en", KeyboardElement.SYMBOLS))
        dump("en-more-symbols", rows("en", KeyboardElement.SYMBOLS_SHIFTED))
    }
}
