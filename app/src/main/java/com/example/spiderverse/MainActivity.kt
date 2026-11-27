package com.example.spiderverse

import android.content.res.Configuration
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalResources
import java.util.Locale
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.spiderverse.data.ThemeMode
import com.example.spiderverse.ui.SpiderViewModel
import com.example.spiderverse.ui.theme.SpiderVerseTheme

class MainActivity : ComponentActivity() {
    private val viewModel: SpiderViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val theme by viewModel.theme.collectAsStateWithLifecycle()
            val language by viewModel.language.collectAsStateWithLifecycle()
            val dark = theme == ThemeMode.DARK || (theme == ThemeMode.SYSTEM && isSystemInDarkTheme())
            SideEffect {
                enableEdgeToEdge(
                    statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
                    navigationBarStyle = if (dark) SystemBarStyle.dark(Color.TRANSPARENT)
                    else SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
                )
            }
            val currentConfiguration = LocalConfiguration.current
            val translated = remember(currentConfiguration, language) {
                val configuration = Configuration(currentConfiguration).apply {
                    setLocale(Locale.forLanguageTag(language.tag))
                }
                createConfigurationContext(configuration).resources
            }
            CompositionLocalProvider(LocalResources provides translated) {
                SpiderVerseTheme(dark) { SpiderVerseApp(viewModel) }
            }
        }
    }
}
