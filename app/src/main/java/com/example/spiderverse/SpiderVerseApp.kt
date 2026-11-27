package com.example.spiderverse

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.spiderverse.data.CatalogItem
import com.example.spiderverse.data.ItemKind
import com.example.spiderverse.navigation.Screen
import com.example.spiderverse.ui.SpiderViewModel
import com.example.spiderverse.ui.components.BottomNavBar
import com.example.spiderverse.ui.screens.*
import com.example.spiderverse.ui.theme.Paper

@Composable
fun SpiderVerseApp(viewModel: SpiderViewModel) {
    val nav = rememberNavController()
    val session by viewModel.session.collectAsStateWithLifecycle()
    val start = remember { if (session == null) Screen.AUTH else Screen.HOME }
    val entry by nav.currentBackStackEntryAsState()
    val current = Screen.entries.firstOrNull { it.route == entry?.destination?.route } ?: start
    val catalog by viewModel.catalog.collectAsStateWithLifecycle()
    val favorites by viewModel.favorites.collectAsStateWithLifecycle()
    val storageError by viewModel.storageError.collectAsStateWithLifecycle()
    val ownFavorites = favorites.filter { it.email == session?.email }
    val savedIds = ownFavorites.mapTo(hashSetOf()) { it.itemId }
    val isFavorite: (String) -> Boolean = savedIds::contains

    val back: () -> Unit = { nav.popBackStack() }
    val goHome: () -> Unit = {
        nav.navigate(Screen.HOME.route) {
            popUpTo(nav.graph.id)
            launchSingleTop = true
        }
    }
    val openAuth: () -> Unit = {
        viewModel.clearAuthError()
        nav.navigate(Screen.AUTH.route) { launchSingleTop = true }
    }
    val toggleFavorite: (String) -> Unit = { id ->
        if (session?.email == null) openAuth() else viewModel.toggleFavorite(id)
    }
    val openItem: (CatalogItem) -> Unit = { item ->
        val screen = when (item.kind) {
            ItemKind.CHARACTER -> Screen.CHARACTER_DETAIL
            ItemKind.COMIC -> Screen.COMIC_DETAIL
            ItemKind.FILM -> Screen.FILM_DETAIL
            ItemKind.SERIES -> Screen.SERIES_DETAIL
        }
        nav.navigate(screen.routeTo(item.id)) { launchSingleTop = true }
    }
    val selectTab: (Screen) -> Unit = { tab ->
        nav.navigate(tab.route) {
            popUpTo(Screen.HOME.route)
            launchSingleTop = true
        }
    }

    Column(Modifier.fillMaxSize().background(Paper).imePadding()) {
        NavHost(
            navController = nav,
            startDestination = start.route,
            modifier = Modifier.weight(1f),
            enterTransition = { fadeIn(tween(180)) },
            exitTransition = { fadeOut(tween(140)) }
        ) {
            composable(Screen.AUTH.route) {
                val busy by viewModel.busy.collectAsStateWithLifecycle()
                val error by viewModel.authError.collectAsStateWithLifecycle()
                AuthScreen(
                    hasGuestSession = session != null,
                    busy = busy,
                    error = error,
                    onClearError = viewModel::clearAuthError,
                    onSubmit = { email, password, create -> viewModel.authenticate(email, password, create, goHome) },
                    onGuest = {
                        viewModel.guest()
                        if (!nav.popBackStack()) goHome()
                    }
                )
            }
            composable(Screen.HOME.route) {
                HomeScreen(isFavorite, toggleFavorite, { screen ->
                    if (screen == Screen.FAVORITES) selectTab(screen) else nav.navigate(screen.route)
                }, { id -> nav.navigate(Screen.CHARACTER_DETAIL.routeTo(id)) })
            }
            composable(Screen.CHARACTERS.route) {
                CharactersScreen(isFavorite, toggleFavorite, { nav.navigate(Screen.CHARACTER_DETAIL.routeTo(it)) }, back)
            }
            composable(Screen.CHARACTER_DETAIL.route) {
                CharacterDetailScreen(it.arguments?.getString("id").orEmpty(), isFavorite, toggleFavorite, back)
            }
            composable(Screen.COMICS.route) {
                ComicsScreen(isFavorite, toggleFavorite, { nav.navigate(Screen.COMIC_DETAIL.routeTo(it)) }, back)
            }
            composable(Screen.COMIC_DETAIL.route) {
                ComicDetailScreen(it.arguments?.getString("id").orEmpty(), isFavorite, toggleFavorite, back)
            }
            composable(Screen.FILMS.route) {
                FilmsScreen(isFavorite, toggleFavorite, { nav.navigate(Screen.FILM_DETAIL.routeTo(it)) }, back)
            }
            composable(Screen.SERIES.route) {
                FilmsScreen(isFavorite, toggleFavorite, { nav.navigate(Screen.SERIES_DETAIL.routeTo(it)) }, back, series = true)
            }
            composable(Screen.FILM_DETAIL.route) {
                FilmDetailScreen(it.arguments?.getString("id").orEmpty(), isFavorite, toggleFavorite, back)
            }
            composable(Screen.SERIES_DETAIL.route) {
                FilmDetailScreen(it.arguments?.getString("id").orEmpty(), isFavorite, toggleFavorite, back, series = true)
            }
            composable(Screen.SEARCH.route) {
                val results by viewModel.results.collectAsStateWithLifecycle()
                SearchScreen(results, viewModel::setSearch, isFavorite, toggleFavorite, openItem)
            }
            composable(Screen.FAVORITES.route) {
                FavoritesScreen(catalog, ownFavorites, session?.email, openAuth, toggleFavorite, openItem, viewModel::editNote)
            }
            composable(Screen.ABOUT.route) {
                val theme by viewModel.theme.collectAsStateWithLifecycle()
                val language by viewModel.language.collectAsStateWithLifecycle()
                AboutScreen(theme, viewModel::setTheme, language, viewModel::setLanguage, session?.email, openAuth, viewModel::guest)
            }
        }

        if (current != Screen.AUTH) {
            BottomNavBar(selectedIndex = current.tab, onSelect = { index ->
                selectTab(listOf(Screen.HOME, Screen.SEARCH, Screen.FAVORITES, Screen.ABOUT)[index])
            })
        }
    }
    storageError?.let {
        AlertDialog(
            onDismissRequest = viewModel::clearStorageError,
            text = { Text(stringResource(it)) },
            confirmButton = {
                TextButton(onClick = viewModel::clearStorageError) { Text(stringResource(R.string.ok)) }
            }
        )
    }
}
