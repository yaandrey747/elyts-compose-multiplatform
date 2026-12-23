package components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.components.preview.PreviewColumn
import components.extensions.rippleClickable
import components.components.HSpacer
import models.ProductScreenEvent
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
internal fun BadgeClicked(
    title: String,
    eventHandler: (ProductScreenEvent) -> Unit,
) {
    Row(
        modifier = Modifier
            .background(color = AppTheme.colors.primary500)
            .rippleClickable { eventHandler(ProductScreenEvent.BadgeClick) }
            .padding(vertical = 5.5.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = AppTheme.colors.neutral500,
            style = AppTheme.typography.caption_10
        )

        HSpacer(4)

        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            tint = AppTheme.colors.neutral500,
            contentDescription = null,
            modifier = Modifier
                .size(16.dp)
                .padding(2.dp)
        )
    }
}

@Composable
internal fun Badge(
    title: String
) {
    Box(
        modifier = Modifier
            .background(color = AppTheme.colors.primary100)
            .padding(vertical = 5.5.dp, horizontal = 8.dp)
    ) {
        Text(
            text = title,
            color = AppTheme.colors.primary500,
            style = AppTheme.typography.caption_10,
        )
    }
}

@Preview
@Composable
private fun Preview() {
    PreviewColumn {
        BadgeClicked(title = "Осень-зима 24/25") {}

        Badge(title = "Best price")
    }
}