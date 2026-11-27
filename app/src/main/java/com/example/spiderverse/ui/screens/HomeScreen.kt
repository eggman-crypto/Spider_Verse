package com.example.spiderverse.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spiderverse.R
import com.example.spiderverse.data.SampleData
import com.example.spiderverse.navigation.Screen
import com.example.spiderverse.ui.components.AppTopBar
import com.example.spiderverse.ui.components.CategoryTile
import com.example.spiderverse.ui.components.FavoriteButton
import com.example.spiderverse.ui.components.SectionHeader
import com.example.spiderverse.ui.theme.InkDark
import com.example.spiderverse.ui.theme.MistBlue
import com.example.spiderverse.ui.theme.MossGreen
import com.example.spiderverse.ui.theme.Paper

/**
 * Главный экран: заголовок, подзаголовок, сетка категорий 2×2
 * и карточка «Сегодня в фокусе».
 */
@Composable
fun HomeScreen(
    isFavorite: (String) -> Boolean,
    onToggleFavorite: (String) -> Unit,
    onOpen: (Screen) -> Unit,
    onOpenCharacter: (String) -> Unit
) {
    val focus = SampleData.characters.first { it.id == "char_miles" }

    Column(modifier = Modifier.fillMaxSize()) {
        AppTopBar(
            title = Screen.HOME.title,
            actionIcon = R.drawable.ic_bookmark,
            actionDescription = stringResource(R.string.favorites),
            onAction = { onOpen(Screen.FAVORITES) }
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Надзаголовок и главный заголовок экрана
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = stringResource(R.string.universe_encyclopedia),
                    style = MaterialTheme.typography.labelSmall,
                    color = MossGreen
                )
                Text(
                    text = stringResource(R.string.home_heading),
                    style = MaterialTheme.typography.displayLarge,
                    color = InkDark
                )
            }

            // Сетка из четырёх категорий
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    CategoryTile(
                        image = R.drawable.cat_personazhi,
                        label = stringResource(R.string.characters),
                        count = SampleData.characters.size.toString(),
                        onClick = { onOpen(Screen.CHARACTERS) },
                        modifier = Modifier.weight(1f)
                    )
                    CategoryTile(
                        image = R.drawable.cat_comics,
                        label = stringResource(R.string.comics),
                        count = SampleData.comics.size.toString(),
                        onClick = { onOpen(Screen.COMICS) },
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    CategoryTile(
                        image = R.drawable.cat_films,
                        label = stringResource(R.string.films),
                        count = SampleData.films.size.toString(),
                        onClick = { onOpen(Screen.FILMS) },
                        modifier = Modifier.weight(1f)
                    )
                    CategoryTile(
                        image = R.drawable.cat_series,
                        label = stringResource(R.string.series),
                        count = SampleData.series.size.toString(),
                        onClick = { onOpen(Screen.SERIES) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Блок «Сегодня в фокусе» с карточкой персонажа дня
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionHeader(title = stringResource(R.string.today_focus))
                FocusCard(
                    name = focus.name,
                    description = focus.bio.substringBefore(". ") + ".",
                    image = R.drawable.focus_miles,
                    isFavorite = isFavorite(focus.id),
                    onToggleFavorite = { onToggleFavorite(focus.id) },
                    onClick = { onOpenCharacter(focus.id) }
                )
            }
        }
    }
}

/** Карточка «Персонаж дня» на сине-зелёной подложке. */
@Composable
private fun FocusCard(
    name: String,
    description: String,
    image: Int,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MistBlue)
            .clickable(onClick = onClick)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Image(
            painter = painterResource(image),
            contentDescription = name,
            modifier = Modifier
                .size(width = 94.dp, height = 116.dp)
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = stringResource(R.string.character_of_day),
                fontSize = 12.sp,
                lineHeight = 14.52.sp,
                fontWeight = FontWeight.Bold,
                color = MossGreen
            )
            Text(
                text = name,
                style = MaterialTheme.typography.titleMedium,
                color = InkDark
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = InkDark
            )
        }
        FavoriteButton(isFavorite = isFavorite, onToggle = onToggleFavorite)
    }
}
