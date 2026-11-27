package com.example.spiderverse.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

internal data class AppPalette(
    val ink: Color,
    val accent: Color,
    val panel: Color,
    val paper: Color,
    val header: Color,
    val onHeader: Color
)

internal val LocalAppPalette = staticCompositionLocalOf<AppPalette> { error("SpiderVerseTheme is required") }

val InkDark: Color @Composable get() = LocalAppPalette.current.ink
val MossGreen: Color @Composable get() = LocalAppPalette.current.accent
val MistBlue: Color @Composable get() = LocalAppPalette.current.panel
val Paper: Color @Composable get() = LocalAppPalette.current.paper
val InkSoft: Color @Composable get() = LocalAppPalette.current.ink.copy(alpha = 0.78f)
val HeaderBackground: Color @Composable get() = LocalAppPalette.current.header
val HeaderForeground: Color @Composable get() = LocalAppPalette.current.onHeader
