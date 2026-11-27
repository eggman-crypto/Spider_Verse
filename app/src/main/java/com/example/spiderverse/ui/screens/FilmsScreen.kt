package com.example.spiderverse.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.spiderverse.R
import com.example.spiderverse.data.SampleData
import com.example.spiderverse.navigation.Screen
import com.example.spiderverse.ui.components.AppTopBar
import com.example.spiderverse.ui.components.PosterCard
import com.example.spiderverse.ui.components.SectionHeader

/**
 * Каталог фильмов: сетка постеров по два в ряд.
 */
@Composable
fun FilmsScreen(
    isFavorite: (String) -> Boolean,
    onToggleFavorite: (String) -> Unit,
    onOpenFilm: (String) -> Unit,
    onBack: () -> Unit,
    series: Boolean = false
) {
    val entries = if (series) SampleData.series else SampleData.films
    Column(modifier = Modifier.fillMaxSize()) {
        AppTopBar(title = (if (series) Screen.SERIES else Screen.FILMS).title, onBack = onBack)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                SectionHeader(title = stringResource(R.string.release_date), trailing = entries.size.toString())
            }
            items(items = entries.chunked(2), key = { row -> row.first().id }) { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    row.forEach { film ->
                        PosterCard(
                            poster = film.poster,
                            title = film.title,
                            year = film.year,
                            isFavorite = isFavorite(film.id),
                            onToggleFavorite = { onToggleFavorite(film.id) },
                            onClick = { onOpenFilm(film.id) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    // Если в последнем ряду один фильм — добиваем пустым местом
                    if (row.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}
