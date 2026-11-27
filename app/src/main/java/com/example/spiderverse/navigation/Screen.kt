package com.example.spiderverse.navigation

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.spiderverse.R

enum class Screen(@param:StringRes val titleRes: Int, val tab: Int, val hasId: Boolean = false) {
    HOME(R.string.app_name, 0),
    CHARACTERS(R.string.characters, 0),
    CHARACTER_DETAIL(R.string.character, 0, true),
    COMICS(R.string.comics, 0),
    COMIC_DETAIL(R.string.comic, 0, true),
    FILMS(R.string.films, 0),
    SERIES(R.string.series, 0),
    FILM_DETAIL(R.string.film, 0, true),
    SERIES_DETAIL(R.string.series_item, 0, true),
    SEARCH(R.string.search, 1),
    FAVORITES(R.string.favorites, 2),
    ABOUT(R.string.about, 3),
    AUTH(R.string.sign_in, 2);

    val baseRoute = name.lowercase(java.util.Locale.ROOT)
    val route = if (hasId) "$baseRoute/{id}" else baseRoute
    val title: String @Composable get() = stringResource(titleRes)

    fun routeTo(id: String) = "$baseRoute/${android.net.Uri.encode(id)}"
}
