package components.components.buttons

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import components.extensions.rippleClickable
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
fun ElytsFilledButton(
    text: String,
    modifier: Modifier,
    enabled: Boolean = true,
    startIcon: @Composable RowScope.(contentColor: Color) -> Unit = {},
    endIcon: @Composable RowScope.(contentColor: Color) -> Unit = {},
    onClick: () -> Unit
) {
    val bgColor = if (enabled) {
        AppTheme.colors.neutral500
    } else {
        AppTheme.colors.neutral200
    }

    val contentColor = if (enabled) {
        AppTheme.colors.neutral
    } else {
        AppTheme.colors.neutral50
    }

    Box(
        modifier = modifier
            .height(48.dp)
            .background(bgColor)
            .rippleClickable(onClick),
        contentAlignment = Alignment.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            startIcon(contentColor)

            Text(
                text = text,
                color = contentColor,
                style = AppTheme.typography.button
            )

            endIcon(contentColor)
        }
    }
}


@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        ElytsFilledButton(text = "Смотреть коллекцию", modifier = Modifier.width(328.dp)) {

        }
    }
}