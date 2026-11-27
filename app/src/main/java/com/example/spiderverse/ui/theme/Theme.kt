package com.example.spiderverse.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.res.colorResource
import com.example.spiderverse.R

@Composable
fun SpiderVerseTheme(dark: Boolean = false, content: @Composable () -> Unit) {
    val palette = AppPalette(
        ink = colorResource(if (dark) R.color.spider_dark_ink else R.color.spider_ink),
        accent = colorResource(if (dark) R.color.spider_dark_accent else R.color.spider_accent),
        panel = colorResource(if (dark) R.color.spider_dark_panel else R.color.spider_panel),
        paper = colorResource(if (dark) R.color.spider_dark_paper else R.color.spider_paper),
        header = colorResource(if (dark) R.color.spider_dark_header else R.color.spider_ink),
        onHeader = colorResource(R.color.spider_paper)
    )
    val scheme = (if (dark) darkColorScheme() else lightColorScheme()).copy(
        primary = palette.accent,
        onPrimary = palette.paper,
        secondary = palette.panel,
        onSecondary = palette.ink,
        background = palette.paper,
        onBackground = palette.ink,
        surface = palette.paper,
        onSurface = palette.ink,
        surfaceVariant = palette.panel,
        onSurfaceVariant = palette.ink,
        outline = palette.accent
    )
    CompositionLocalProvider(LocalAppPalette provides palette) {
        MaterialTheme(colorScheme = scheme, typography = AppTypography, content = content)
    }
}
