package com.example.spiderverse.ui.screens

import android.content.Intent
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spiderverse.R
import com.example.spiderverse.data.Appearance
import com.example.spiderverse.data.SampleData
import com.example.spiderverse.navigation.Screen
import com.example.spiderverse.ui.components.AppTopBar
import com.example.spiderverse.ui.components.FavoriteButton
import com.example.spiderverse.ui.components.SectionHeader
import com.example.spiderverse.ui.theme.InkDark
import com.example.spiderverse.ui.theme.MistBlue
import com.example.spiderverse.ui.theme.MossGreen
import com.example.spiderverse.ui.theme.Paper

/**
 * Карточка персонажа: фотография, биография, способности,
 * связи и список появлений.
 */
@Composable
fun CharacterDetailScreen(
    characterId: String,
    isFavorite: (String) -> Boolean,
    onToggleFavorite: (String) -> Unit,
    onBack: () -> Unit
) {
    val character = SampleData.characters.firstOrNull { it.id == characterId } ?: return
    val context = LocalContext.current
    var abilityIndex by remember(characterId) { mutableIntStateOf(0) }

    Column(modifier = Modifier.fillMaxSize()) {
        AppTopBar(
            title = Screen.CHARACTER_DETAIL.title,
            onBack = onBack,
            actionIcon = R.drawable.ic_share_2,
            actionDescription = stringResource(R.string.share),
            onAction = {
                val message = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, character.name + "\n\n" + character.bio)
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
            Image(
                painter = painterResource(character.detailImage),
                contentDescription = character.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            // Имя, псевдоним и кнопка «избранное»
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = character.name,
                        style = MaterialTheme.typography.headlineMedium,
                        color = InkDark
                    )
                    Text(
                        text = character.alias.uppercase(),
                        style = MaterialTheme.typography.labelLarge,
                        color = MossGreen
                    )
                }
                FavoriteButton(
                    isFavorite = isFavorite(character.id),
                    onToggle = { onToggleFavorite(character.id) }
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionHeader(title = stringResource(R.string.bio))
                Text(
                    text = character.bio,
                    style = MaterialTheme.typography.bodyLarge,
                    color = InkDark
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionHeader(title = stringResource(R.string.abilities))
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    character.abilities.forEachIndexed { index, ability ->
                        AbilityChip(
                            text = ability,
                            selected = index == abilityIndex,
                            onClick = { abilityIndex = index }
                        )
                    }
                }
                Text(SampleData.abilityDescriptions.getValue(character.abilities[abilityIndex]), color = InkDark, style = MaterialTheme.typography.bodyLarge)
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                SectionHeader(title = stringResource(R.string.relations))
                Text(
                    text = character.relations,
                    style = MaterialTheme.typography.bodyLarge,
                    color = InkDark
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SectionHeader(title = stringResource(R.string.appearances), trailing = character.appearances.size.toString())
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    character.appearances.forEach { appearance ->
                        AppearanceCard(
                            appearance = appearance,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

/** «Таблетка» способности: выбранная залита зелёным. */
@Composable
private fun AbilityChip(text: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .height(32.dp)
            .clip(CircleShape)
            .background(if (selected) MossGreen else Paper)
            .border(1.dp, MossGreen, CircleShape)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) Paper else InkDark
        )
    }
}

/** Плашка одного появления: название выпуска и подпись. */
@Composable
private fun AppearanceCard(appearance: Appearance, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .border(1.dp, MistBlue, RoundedCornerShape(8.dp))
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = appearance.title,
            style = MaterialTheme.typography.titleSmall.copy(letterSpacing = (-0.3).sp),
            color = InkDark,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = appearance.subtitle,
            style = MaterialTheme.typography.labelLarge,
            color = MossGreen
        )
    }
}
