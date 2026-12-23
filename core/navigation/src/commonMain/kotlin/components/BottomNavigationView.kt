package components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.EaseIn
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.extensions.rippleClickable
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import shared.AppTheme
import shared.LocalBottomNavVisibility

@Composable
fun BottomNavigationView(
    items: List<BottomNavItem>,
    onClickItem: (BottomNavItemType) -> Unit
) {
    val localBottomNavVisibility = LocalBottomNavVisibility.current

    AnimatedVisibility(
        visible = localBottomNavVisibility.value,
        enter = slideInVertically(
            animationSpec = tween(easing = LinearOutSlowInEasing)
        ) { it / 2 },
        exit = slideOutVertically(
            animationSpec = tween(easing = FastOutLinearInEasing)
        ) { it / 2 }
    ) {
        Surface(
            modifier = Modifier,
            shadowElevation = AppTheme.dimensions.value16.dp,
            color = AppTheme.colors.white,
        ) {
            Row(
                modifier = Modifier
                    .navigationBarsPadding()
                    .fillMaxWidth()
                    .height(58.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEach { item ->
                    BottomNavItemView(
                        item = item,
                        onClickItem = onClickItem
                    )
                }
            }
        }
    }
}

@Composable
internal fun BottomNavItemView(
    item: BottomNavItem,
    onClickItem: (BottomNavItemType) -> Unit
) {
    Column(
        modifier = Modifier.rippleClickable { onClickItem(item.type) },
        verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            painter = painterResource(item.icon),
            contentDescription = null,
            tint = if (item.selected) {
                AppTheme.colors.primary500
            } else {
                AppTheme.colors.neutral300
            }
        )

        Text(
            text = stringResource(item.title),
            color = if (item.selected) {
                AppTheme.colors.primary500
            } else {
                AppTheme.colors.neutral300
            },
            style = AppTheme.typography.caption_10
        )
    }
}