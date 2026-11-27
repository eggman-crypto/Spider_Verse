package com.example.spiderverse.ui.screens

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
 * Карточка выпуска комикса: обложка, краткие сведения,
 * таблица характеристик, описание и плашка коллекции.
 */
@Composable
fun ComicDetailScreen(
    comicId: String,
    isFavorite: (String) -> Boolean,
    onToggleFavorite: (String) -> Unit,
    onBack: () -> Unit
) {
    val comic = SampleData.comics.firstOrNull { it.id == comicId } ?: return
    val context = LocalContext.current

    Column(modifier = Modifier.fillMaxSize()) {
        AppTopBar(
            title = Screen.COMIC_DETAIL.title,
            onBack = onBack,
            actionIcon = R.drawable.ic_share_2,
            actionDescription = stringResource(R.string.share),
            onAction = {
                val message = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, comic.title + "\n\n" + comic.annotation)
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
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(244.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Image(
                    painter = painterResource(comic.cover),
                    contentDescription = comic.title,
                    modifier = Modifier
                        .width(166.dp)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = comic.series,
                            style = MaterialTheme.typography.labelSmall,
                            color = MossGreen
                        )
                        Text(
                            text = comic.shortTitle,
                            style = MaterialTheme.typography.headlineSmall,
                            color = InkDark
                        )
                        Text(
                            text = comic.issue,
                            style = MaterialTheme.typography.titleMedium,
                            color = InkDark
                        )
                    }
                    FavoriteButton(
                        isFavorite = isFavorite(comic.id),
                        onToggle = { onToggleFavorite(comic.id) }
                    )
                }
            }

            InfoCard {
                DetailRow(label = stringResource(R.string.year), value = comic.year)
                DetailRow(label = stringResource(R.string.author), value = comic.authors)
                DetailRow(label = stringResource(R.string.artist), value = comic.artist)
                DetailRow(label = stringResource(R.string.comic_series), value = comic.seriesTitle)
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionHeader(title = stringResource(R.string.description))
                Text(
                    text = comic.annotation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkDark
                )
            }

            if (comic.rating.isNotEmpty()) Row(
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
                    text = comic.rating,
                    fontSize = 14.sp,
                    lineHeight = 16.94.sp,
                    fontWeight = FontWeight.Bold,
                    color = MossGreen
                )
            }
        }
    }
}
