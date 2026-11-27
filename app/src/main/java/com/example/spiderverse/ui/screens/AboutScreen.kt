package com.example.spiderverse.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.spiderverse.R
import com.example.spiderverse.data.InterfaceLanguage
import com.example.spiderverse.data.ThemeMode
import com.example.spiderverse.navigation.Screen
import com.example.spiderverse.ui.components.AppTopBar
import com.example.spiderverse.ui.components.SectionHeader
import com.example.spiderverse.ui.components.SettingRow
import com.example.spiderverse.ui.theme.InkDark
import com.example.spiderverse.ui.theme.MistBlue

@Composable
fun AboutScreen(
    theme: ThemeMode,
    onThemeChange: (ThemeMode) -> Unit,
    language: InterfaceLanguage,
    onLanguageChange: (InterfaceLanguage) -> Unit,
    email: String?,
    onSignIn: () -> Unit,
    onSignOut: () -> Unit
) {
    var showThemes by remember { mutableStateOf(false) }
    var showLanguages by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize()) {
        AppTopBar(Screen.ABOUT.title)
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                Modifier.fillMaxWidth().background(MistBlue, RoundedCornerShape(12.dp)).padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(stringResource(R.string.app_name), color = InkDark, style = MaterialTheme.typography.headlineMedium)
                Text(stringResource(R.string.about_description), color = InkDark, textAlign = TextAlign.Center)
            }
            SectionHeader(stringResource(R.string.info))
            Text(stringResource(R.string.about_author), color = InkDark)
            Text(stringResource(R.string.about_version), color = InkDark)
            SectionHeader(stringResource(R.string.settings))
            SettingRow(
                icon = R.drawable.ic_sun_moon,
                title = stringResource(R.string.theme),
                value = stringResource(theme.label),
                onClick = { showThemes = true }
            )
            SettingRow(
                icon = R.drawable.ic_languages,
                title = stringResource(R.string.language),
                value = stringResource(language.label),
                onClick = { showLanguages = true }
            )
            SettingRow(
                icon = R.drawable.ic_shield_check,
                title = stringResource(R.string.profile),
                value = email ?: stringResource(R.string.guest),
                onClick = if (email == null) onSignIn else null
            )
            if (email != null) {
                TextButton(onClick = onSignOut) { Text(stringResource(R.string.sign_out)) }
            }
            Text(stringResource(R.string.unofficial), color = InkDark, style = MaterialTheme.typography.bodySmall)
        }
    }
    if (showLanguages) {
        AlertDialog(
            onDismissRequest = { showLanguages = false },
            title = { Text(stringResource(R.string.language)) },
            text = {
                Column {
                    Text(stringResource(R.string.catalog_language))
                    InterfaceLanguage.entries.forEach { option ->
                        TextButton(onClick = { onLanguageChange(option); showLanguages = false }) {
                            Text(stringResource(option.label))
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showLanguages = false }) { Text(stringResource(R.string.cancel)) }
            }
        )
    }
    if (showThemes) {
        AlertDialog(
            onDismissRequest = { showThemes = false },
            title = { Text(stringResource(R.string.theme)) },
            text = {
                Column {
                    ThemeMode.entries.forEach { mode ->
                        TextButton(onClick = { onThemeChange(mode); showThemes = false }) {
                            Text(stringResource(mode.label))
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showThemes = false }) { Text(stringResource(R.string.cancel)) }
            }
        )
    }
}

private val ThemeMode.label: Int
    get() = when (this) {
        ThemeMode.SYSTEM -> R.string.theme_system
        ThemeMode.LIGHT -> R.string.theme_light
        ThemeMode.DARK -> R.string.theme_dark
    }

private val InterfaceLanguage.label: Int
    get() = when (this) {
        InterfaceLanguage.RUSSIAN -> R.string.language_russian
        InterfaceLanguage.ENGLISH -> R.string.language_english
    }