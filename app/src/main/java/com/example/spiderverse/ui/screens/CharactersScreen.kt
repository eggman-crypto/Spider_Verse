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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.spiderverse.R
import com.example.spiderverse.data.SampleData
import com.example.spiderverse.navigation.Screen
import com.example.spiderverse.ui.components.AppTopBar
import com.example.spiderverse.ui.components.ListCard
import com.example.spiderverse.ui.components.SearchField
import com.example.spiderverse.ui.components.SectionHeader

/**
 * Список персонажей с поиском по имени и псевдониму.
 * Поле поиска фильтрует список «на лету».
 */
@Composable
fun CharactersScreen(
    isFavorite: (String) -> Boolean,
    onToggleFavorite: (String) -> Unit,
    onOpenCharacter: (String) -> Unit,
    onBack: () -> Unit
) {
    var query by remember { mutableStateOf("") }

    val filtered = SampleData.characters.filter { character ->
        query.isBlank() ||
            character.name.contains(query, ignoreCase = true) ||
            character.alias.contains(query, ignoreCase = true)
    }

    Column(modifier = Modifier.fillMaxSize()) {
        AppTopBar(title = Screen.CHARACTERS.title, onBack = onBack)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                SearchField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = stringResource(R.string.character_search_hint)
                )
            }
            item {
                SectionHeader(
                    title = stringResource(R.string.all_characters),
                    trailing = filtered.size.toString()
                )
            }
            items(items = filtered, key = { it.id }) { character ->
                ListCard(
                    image = character.photo,
                    title = character.name,
                    meta = character.alias,
                    isFavorite = isFavorite(character.id),
                    onToggleFavorite = { onToggleFavorite(character.id) },
                    onClick = { onOpenCharacter(character.id) }
                )
            }
        }
    }
}
