package com.example.spiderverse.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.spiderverse.R
import com.example.spiderverse.data.CatalogItem
import com.example.spiderverse.data.ItemKind
import com.example.spiderverse.navigation.Screen
import com.example.spiderverse.ui.components.AppTopBar
import com.example.spiderverse.ui.components.FilterChips
import com.example.spiderverse.ui.components.ListCard
import com.example.spiderverse.ui.components.SearchField
import com.example.spiderverse.ui.components.SectionHeader
import com.example.spiderverse.ui.theme.InkDark

@Composable
fun SearchScreen(
    results: List<CatalogItem>,
    onSearch: (String, ItemKind?) -> Unit,
    isFavorite: (String) -> Boolean,
    onToggleFavorite: (String) -> Unit,
    onOpen: (CatalogItem) -> Unit
) {
    var query by rememberSaveable { mutableStateOf("") }
    var filterIndex by rememberSaveable { mutableIntStateOf(0) }
    LaunchedEffect(query, filterIndex) {
        onSearch(query, ItemKind.entries.getOrNull(filterIndex - 1))
    }

    Column(Modifier.fillMaxSize()) {
        AppTopBar(Screen.SEARCH.title)
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                SearchField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = stringResource(R.string.catalog_search_hint)
                )
            }
            item { CatalogFilters(filterIndex) { filterIndex = it } }
            item { SectionHeader(stringResource(R.string.results), trailing = results.size.toString()) }
            if (results.isEmpty()) {
                item { Text(stringResource(R.string.no_results), color = InkDark) }
            }
            items(results, key = CatalogItem::id) { item ->
                CatalogCard(item, isFavorite(item.id), { onToggleFavorite(item.id) }, { onOpen(item) })
            }
        }
    }
}

@Composable
internal fun CatalogFilters(selected: Int, onSelect: (Int) -> Unit) {
    FilterChips(
        labels = listOf(
            stringResource(R.string.all),
            Screen.CHARACTERS.title,
            Screen.COMICS.title,
            Screen.FILMS.title,
            Screen.SERIES.title
        ),
        selectedIndex = selected,
        onSelect = onSelect
    )
}

@Composable
internal fun CatalogCard(item: CatalogItem, saved: Boolean, toggle: () -> Unit, open: () -> Unit) {
    ListCard(
        image = item.image,
        title = item.title,
        meta = item.meta,
        description = item.description,
        isFavorite = saved,
        onToggleFavorite = toggle,
        onClick = open
    )
}
