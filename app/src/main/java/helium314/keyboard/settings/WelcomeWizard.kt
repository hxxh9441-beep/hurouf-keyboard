// SPDX-License-Identifier: GPL-3.0-only
package helium314.keyboard.settings

import android.content.Context
import android.content.Intent
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import helium314.keyboard.latin.R
import helium314.keyboard.latin.utils.Theme
import helium314.keyboard.latin.utils.UncachedInputMethodManagerUtils
import helium314.keyboard.latin.utils.previewDark
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// Setup wizard: calm, centered, one step at a time (own colors, system font, no third-party assets)
private val Brand = Color(0xFF0F766E)
private val BrandDark = Color(0xFF2BB3A6)

@Composable
fun WelcomeWizard(
    close: () -> Unit,
    finish: () -> Unit
) {
    val ctx = LocalContext.current
    val imm = ctx.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
    fun determineStep(): Int = when {
        !UncachedInputMethodManagerUtils.isThisImeEnabled(ctx, imm) -> 0
        !UncachedInputMethodManagerUtils.isThisImeCurrent(ctx, imm) -> 2
        else -> 3
    }
    var step by rememberSaveable { mutableIntStateOf(determineStep()) }
    val scope = rememberCoroutineScope { Dispatchers.IO }
    LaunchedEffect(step) {
        if (step == 2)
            scope.launch {
                while (step == 2 && !UncachedInputMethodManagerUtils.isThisImeCurrent(ctx, imm)) {
                    delay(50)
                }
                step = 3
            }
    }
    val dark = isSystemInDarkTheme()
    val background = if (dark) Color(0xFF000000) else Color(0xFFF5F5F7)
    val card = if (dark) Color(0xFF1C1C1E) else Color.White
    val primaryText = if (dark) Color.White else Color(0xFF111111)
    val secondaryText = if (dark) Color(0xFF9D9DA3) else Color(0xFF6B6B70)
    val accent = if (dark) BrandDark else Brand
    val appName = stringResource(ctx.applicationInfo.labelRes)
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) {
        step = determineStep()
    }

    Surface(color = background) {
        Box(Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 24.dp), contentAlignment = Alignment.Center) {
            Column(
                Modifier.widthIn(max = 440.dp).fillMaxWidth().verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    Modifier.size(96.dp).clip(RoundedCornerShape(22.dp)).background(Brand),
                    contentAlignment = Alignment.Center
                ) {
                    Image(painterResource(R.drawable.ic_launcher_foreground), null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                }
                Spacer(Modifier.height(24.dp))
                Text(
                    stringResource(if (step == 0) R.string.setup_welcome_title else R.string.setup_steps_title, appName),
                    color = primaryText, fontSize = 32.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center
                )
                if (step == 0) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        stringResource(R.string.hurouf_setup_subtitle),
                        color = secondaryText, fontSize = 17.sp, textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(40.dp))
                    WizardButton(stringResource(R.string.setup_start_action), accent, Color.White) { step = 1 }
                } else {
                    Spacer(Modifier.height(20.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        for (i in 1..3)
                            Box(Modifier.size(8.dp).clip(CircleShape).background(if (i == step) accent else secondaryText.copy(alpha = 0.35f)))
                    }
                    Spacer(Modifier.height(24.dp))
                    val title: String
                    val instruction: String
                    val actionText: String
                    val action: () -> Unit
                    when (step) {
                        1 -> {
                            title = stringResource(R.string.setup_step1_title, appName)
                            instruction = stringResource(R.string.setup_step1_instruction, appName)
                            actionText = stringResource(R.string.setup_step1_action)
                            action = {
                                val intent = Intent()
                                intent.action = Settings.ACTION_INPUT_METHOD_SETTINGS
                                intent.addCategory(Intent.CATEGORY_DEFAULT)
                                launcher.launch(intent)
                            }
                        }
                        2 -> {
                            title = stringResource(R.string.setup_step2_title, appName)
                            instruction = stringResource(R.string.setup_step2_instruction, appName)
                            actionText = stringResource(R.string.setup_step2_action)
                            action = { imm.showInputMethodPicker() }
                        }
                        else -> {
                            title = stringResource(R.string.setup_step3_title)
                            instruction = stringResource(R.string.setup_step3_instruction, appName)
                            actionText = stringResource(R.string.setup_finish_action)
                            action = finish
                        }
                    }
                    Row(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(card).padding(20.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Box(Modifier.size(32.dp).clip(CircleShape).background(accent), contentAlignment = Alignment.Center) {
                            Text(step.toString(), color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.size(16.dp))
                        Column {
                            Text(title, color = primaryText, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(6.dp))
                            Text(instruction, color = secondaryText, fontSize = 16.sp)
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                    WizardButton(actionText, accent, Color.White, action)
                    Spacer(Modifier.height(4.dp))
                    Text(
                        stringResource(R.string.setup_step3_action),
                        color = accent, fontSize = 17.sp, fontWeight = FontWeight.Medium,
                        modifier = Modifier.clickable { close() }.padding(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun WizardButton(text: String, color: Color, textColor: Color, onClick: () -> Unit) {
    Box(
        Modifier.fillMaxWidth().height(52.dp).clip(RoundedCornerShape(14.dp)).background(color).clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(text, color = textColor, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Preview
@Composable
private fun Preview() {
    Theme(previewDark) {
        Surface {
            WelcomeWizard({}) {  }
        }
    }
}
