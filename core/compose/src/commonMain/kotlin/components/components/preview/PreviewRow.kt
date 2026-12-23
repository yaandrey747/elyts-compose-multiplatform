package components.components.preview

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import shared.AppTheme


@Composable
fun PreviewRow(
    modifier: Modifier = Modifier.fillMaxSize(),
    content: @Composable RowScope.() -> Unit
) {
    Row(
        modifier = modifier
            .background(color = AppTheme.colors.white),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) { content() }
}