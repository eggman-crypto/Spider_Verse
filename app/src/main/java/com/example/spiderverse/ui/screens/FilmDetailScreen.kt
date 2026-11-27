package com.example.spiderverse.ui.screens

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.spiderverse.R
import com.example.spiderverse.data.SampleData
import com.example.spiderverse.navigation.Screen
import com.example.spiderverse.ui.components.AppTopBar
import com.example.spiderverse.ui.components.DetailRow
import com.example.spiderverse.ui.components.FavoriteButton
import com.example.spiderverse.ui.components.InfoCard
import com.example.spiderverse.ui.components.SectionHeader
import com.example.spiderverse.ui.theme.InkDark
import com.example.spiderverse.ui.theme.MistBlue
import com.example.spiderverse.ui.theme.MossGreen

/**
 * Карточка фильма: постер, название, характеристики, сюжет и оценка.
 */
@Composable
fun FilmDetailScreen(
    filmId: String,
    isFavorite: (String) -> Boolean,
    onToggleFavorite: (String) -> Unit,
    onBack: () -> Unit,
    series: Boolean = false
) {
    val film = (if (series) SampleData.series else SampleData.films).firstOrNull { it.id == filmId } ?: return
    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxSize()) {
        AppTopBar(
            title = (if (series) Screen.SERIES_DETAIL else Screen.FILM_DETAIL).title,
            onBack = onBack,
            actionIcon = R.drawable.ic_share_2,
            actionDescription = stringResource(R.string.share),
            onAction = {
                val message = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, film.fullTitle + "\n\n" + film.plot)
                }
                context.startActivity(Intent.createChooser(message, null))
            }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            val poster = painterResource(film.poster)
            val portrait = poster.intrinsicSize.height > poster.intrinsicSize.width
            val imageSize = if (portrait) Modifier.align(Alignment.CenterHorizontally)
                .height(288.dp)
                .aspectRatio(poster.intrinsicSize.width / poster.intrinsicSize.height)
            else Modifier.fillMaxWidth().height(228.dp)
            Image(
                painter = poster,
                contentDescription = film.title,
                modifier = imageSize.clip(RoundedCornerShape(12.dp)),
                contentScale = if (portrait) ContentScale.Fit else ContentScale.Crop
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = film.fullTitle,
                        style = MaterialTheme.typography.headlineSmall,
                        color = InkDark
                    )
                    Text(
                        text = "${film.year} • ${film.genre}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MossGreen
                    )
                }
                FavoriteButton(
                    isFavorite = isFavorite(film.id),
                    onToggle = { onToggleFavorite(film.id) }
                )
            }

            InfoCard {
                DetailRow(label = stringResource(R.string.directors), value = film.directors)
                DetailRow(label = if (series) stringResource(R.string.voice_cast) else stringResource(R.string.cast), value = film.actors)
                DetailRow(label = stringResource(R.string.studio), value = film.studio)
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionHeader(title = stringResource(R.string.plot))
                Text(
                    text = film.plot,
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkDark
                )
            }

            if (film.rating.isNotBlank()) Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(MistBlue)
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.catalog_rating),
                    style = MaterialTheme.typography.bodyLarge,
                    color = InkDark
                )
                Text(
                    text = film.rating,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MossGreen
                )
            }
        }
    }
}
