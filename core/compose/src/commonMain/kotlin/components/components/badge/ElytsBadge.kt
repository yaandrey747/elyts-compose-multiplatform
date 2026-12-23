package components.components.badge

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import shared.AppTheme

@Composable
fun ElytsBadge(
    count: Int,
    content: @Composable BoxScope.() -> Unit
) {
    BadgedBox(
        badge = {
            if (count != 0) {
                Box(
                    modifier = Modifier
                        .padding(end = 6.dp, top = 12.dp)
                        .background(AppTheme.colors.primary500)
                        .padding(horizontal = 4.dp, vertical = 1.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = count.toString(),
                        color = AppTheme.colors.white,
                        style = AppTheme.typography.caption_10
                    )
                }
            }
        },
        modifier = Modifier
            .offset(x = 1.5.dp, y = (-0.5).dp),
        content = content
    )
}