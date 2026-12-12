// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.latin.utils

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Color
import helium314.keyboard.latin.R

// Hurouf: settings use the keyboard's own colors (light / dark follow the system), no dynamic wallpaper colors
private val BrandLight = Color(0xFF0F766E)
private val BrandDark = Color(0xFF2BB3A6)

private val lightScheme = lightColorScheme(
    primary = BrandLight, onPrimary = Color.White,
    primaryContainer = Color(0xFFB9E6E1), onPrimaryContainer = Color(0xFF00201D),
    secondary = BrandLight, onSecondary = Color.White,
    background = Color(0xFFD2D4D8), onBackground = Color.Black,
    surface = Color(0xFFD2D4D8), onSurface = Color.Black,
    surfaceVariant = Color(0xFFC3C6CB), onSurfaceVariant = Color(0xFF4A4C50),
    outline = Color(0xFF8E9298), outlineVariant = Color(0xFFABB0B5),
    surfaceContainerLowest = Color.White, surfaceContainerLow = Color(0xFFE6E8EB),
    surfaceContainer = Color(0xFFE2E4E8), surfaceContainerHigh = Color.White, surfaceContainerHighest = Color(0xFFF5F5F7),
)

private val darkScheme = darkColorScheme(
    primary = BrandDark, onPrimary = Color(0xFF00201D),
    primaryContainer = Color(0xFF0F5A54), onPrimaryContainer = Color(0xFFB9E6E1),
    secondary = BrandDark, onSecondary = Color(0xFF00201D),
    background = Color(0xFF2B2B2B), onBackground = Color.White,
    surface = Color(0xFF2B2B2B), onSurface = Color.White,
    surfaceVariant = Color(0xFF464646), onSurfaceVariant = Color(0xFFB5B5BA),
    outline = Color(0xFF7A7A7F), outlineVariant = Color(0xFF5A5A5F),
    surfaceContainerLowest = Color(0xFF1E1E1E), surfaceContainerLow = Color(0xFF303030),
    surfaceContainer = Color(0xFF363636), surfaceContainerHigh = Color(0xFF464646), surfaceContainerHighest = Color(0xFF4F4F4F),
)

@Composable
fun Theme(dark: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val material3 = Typography()
    val colorScheme = if (dark) darkScheme else lightScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(
            titleLarge = material3.titleLarge.copy(fontWeight = FontWeight.Bold),
            titleMedium = material3.titleMedium.copy(fontWeight = FontWeight.Bold),
            titleSmall = material3.titleSmall.copy(fontWeight = FontWeight.Bold)
        ),
        content = content
    )
}

const val previewDark = true
