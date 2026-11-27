package com.example.spiderverse.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.spiderverse.R
import com.example.spiderverse.data.SampleData
import com.example.spiderverse.navigation.Screen
import com.example.spiderverse.ui.components.AppTopBar
import com.example.spiderverse.ui.components.FilterChips
import com.example.spiderverse.ui.components.ListCard
import com.example.spiderverse.ui.components.SearchField
import com.example.spiderverse.ui.components.SectionHeader

/**
 * Каталог комиксов: поиск, фильтры «Все / Классика / Современные»
 * и список выпусков.
 */
@Composable
fun ComicsScreen(
    isFavorite: (String) -> Boolean,
    onToggleFavorite: (String) -> Unit,
    onOpenComic: (String) -> Unit,
    onBack: () -> Unit
) {
    var query by remember { mutableStateOf("") }
    var filterIndex by remember { mutableIntStateOf(0) }

    val filtered = SampleData.comics.filter { comic ->
        val matchesQuery = query.isBlank() ||
            comic.title.contains(query, ignoreCase = true) ||
            comic.authors.contains(query, ignoreCase = true) ||
            comic.series.contains(query, ignoreCase = true) || comic.year.contains(query.trim()) || comic.artist.contains(query, ignoreCase = true)
        val matchesFilter = when (filterIndex) {
            1 -> comic.year.toIntOrNull()?.let { it < 2000 } ?: false   // Классика
            2 -> comic.year.toIntOrNull()?.let { it >= 2000 } ?: false  // Современные
            else -> true
        }
        matchesQuery && matchesFilter
    }

    Column(modifier = Modifier.fillMaxSize()) {
        AppTopBar(title = Screen.COMICS.title, onBack = onBack)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                SearchField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = stringResource(R.string.comic_search_hint)
                )
            }
            item {
                FilterChips(
                    labels = listOf(stringResource(R.string.all), stringResource(R.string.classic), stringResource(R.string.modern)),
                    selectedIndex = filterIndex,
                    onSelect = { filterIndex = it }
                )
            }
            item {
                SectionHeader(title = stringResource(R.string.catalog), trailing = filtered.size.toString())
            }
            items(items = filtered, key = { it.id }) { comic ->
                ListCard(
                    image = comic.cover,
                    title = comic.title,
                    meta = "${comic.year} • ${comic.authors}",
                    description = comic.description,
                    isFavorite = isFavorite(comic.id),
                    onToggleFavorite = { onToggleFavorite(comic.id) },
                    onClick = { onOpenComic(comic.id) },
                    imageWidth = 82,
                    imageHeight = 108
                )
            }
        }
    }
}
