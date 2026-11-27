package com.example.spiderverse.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spiderverse.R
import com.example.spiderverse.ui.theme.InkDark
import com.example.spiderverse.ui.theme.MistBlue
import com.example.spiderverse.ui.theme.MossGreen
import com.example.spiderverse.ui.theme.Paper

/**
 * Нижняя навигация: четыре пункта 88×54 dp, активный пункт — плашка цвета #A1C0C2.
 */
@Composable
fun BottomNavBar(
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        NavItem(R.drawable.ic_house, stringResource(R.string.home)),
        NavItem(R.drawable.ic_search, stringResource(R.string.search)),
        NavItem(R.drawable.ic_heart, stringResource(R.string.favorites)),
        NavItem(R.drawable.ic_info, stringResource(R.string.about))
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Paper)
            .navigationBarsPadding()
    ) {
        HorizontalDivider(thickness = 1.dp, color = MistBlue)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(74.dp)
                .padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { index, item ->
                NavBarItem(
                    item = item,
                    selected = index == selectedIndex,
                    onClick = { onSelect(index) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

private data class NavItem(@param:DrawableRes val icon: Int, val label: String)

@Composable
private fun NavBarItem(item: NavItem, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .height(54.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(if (selected) MistBlue else Paper)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = painterResource(item.icon),
            contentDescription = item.label,
            modifier = Modifier.size(20.dp),
            colorFilter = ColorFilter.tint(if (selected) InkDark else MossGreen)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = item.label,
            fontSize = 11.sp,
            lineHeight = 13.31.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            color = InkDark
        )
    }
}
