package com.example.spiderverse.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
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
import com.example.spiderverse.data.local.db.entities.FavoriteEntity
import com.example.spiderverse.navigation.Screen
import com.example.spiderverse.ui.components.AppTopBar
import com.example.spiderverse.ui.components.SectionHeader
import com.example.spiderverse.ui.theme.InkDark

@Composable
fun FavoritesScreen(
    catalog: List<CatalogItem>,
    favorites: List<FavoriteEntity>,
    email: String?,
    onSignIn: () -> Unit,
    onRemove: (String) -> Unit,
    onOpen: (CatalogItem) -> Unit,
    onEditNote: (String, String) -> Unit
) {
    var filterIndex by rememberSaveable { mutableIntStateOf(0) }
    var editingId by rememberSaveable(email) { mutableStateOf<String?>(null) }
    var note by rememberSaveable(email) { mutableStateOf("") }
    val catalogById = catalog.associateBy(CatalogItem::id)
    val kind = ItemKind.entries.getOrNull(filterIndex - 1)
    val visible = favorites.mapNotNull { favorite ->
        catalogById[favorite.itemId]?.takeIf { kind == null || it.kind == kind }?.let { it to favorite }
    }
    Column(Modifier.fillMaxSize()) {
        AppTopBar(Screen.FAVORITES.title)
        if (email == null) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(stringResource(R.string.favorites_sign_in), color = InkDark)
                Button(onClick = onSignIn) { Text(stringResource(R.string.sign_in)) }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item { CatalogFilters(filterIndex) { filterIndex = it } }
                item { SectionHeader(stringResource(R.string.saved), trailing = visible.size.toString()) }
                if (visible.isEmpty()) {
                    item { Text(stringResource(R.string.empty_favorites), color = InkDark) }
                }
                items(visible, key = { (item, _) -> item.id }) { (item, favorite) ->
                    Column {
                        CatalogCard(item, true, { onRemove(item.id) }, { onOpen(item) })
                        if (favorite.note.isNotBlank()) {
                            Text(favorite.note, Modifier.padding(start = 12.dp, top = 8.dp), color = InkDark, style = MaterialTheme.typography.bodyMedium)
                        }
                        TextButton(onClick = { note = favorite.note; editingId = item.id }) {
                            Text(stringResource(if (favorite.note.isBlank()) R.string.add_note else R.string.edit_note))
                        }
                    }
                }
            }
        }
    }
    editingId?.let { id ->
        AlertDialog(
            onDismissRequest = { editingId = null },
            title = { Text(stringResource(R.string.personal_note)) },
            text = {
                OutlinedTextField(
                    value = note,
                    onValueChange = { if (it.length <= 300) note = it },
                    label = { Text(stringResource(R.string.note)) },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 4
                )
            },
            confirmButton = {
                TextButton(onClick = { onEditNote(id, note); editingId = null }) {
                    Text(stringResource(R.string.save))
                }
            },
            dismissButton = {
                TextButton(onClick = { editingId = null }) { Text(stringResource(R.string.cancel)) }
            }
        )
    }
}
