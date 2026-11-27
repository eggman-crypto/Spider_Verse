package com.example.spiderverse.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.spiderverse.R
import com.example.spiderverse.ui.theme.InkDark
import com.example.spiderverse.ui.theme.MossGreen
import com.example.spiderverse.ui.theme.Paper

/**
 * Круглая кнопка «сердечко» 34×34 dp.
 * Выбранное состояние — заливка зелёным и светлая иконка.
 */
@Composable
fun FavoriteButton(
    isFavorite: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(34.dp)
            .clip(CircleShape)
            .background(if (isFavorite) MossGreen else Paper)
            .border(1.dp, MossGreen, CircleShape)
            .clickable(onClick = onToggle),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.ic_heart),
            contentDescription = if (isFavorite) stringResource(R.string.remove_from_favorites)
            else stringResource(R.string.add_to_favorites),
            modifier = Modifier.size(17.dp),
            colorFilter = ColorFilter.tint(if (isFavorite) Paper else MossGreen)
        )
    }
}

/**
 * Заголовок раздела: слева название, справа необязательный счётчик
 * (например «67 героев»).
 */
@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    trailing: String? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = InkDark
        )
        if (trailing != null) {
            Text(
                text = trailing,
                style = MaterialTheme.typography.labelLarge,
                color = MossGreen
            )
        }
    }
}
