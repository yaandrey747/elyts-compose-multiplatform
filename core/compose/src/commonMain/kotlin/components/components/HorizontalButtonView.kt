package components.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.extensions.rippleClickable
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.ic_chevron_right
import components.components.icons.SupportIcon
import components.components.preview.PreviewColumn
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
fun HorizontalButtonView(
    name: String,
    modifier: Modifier = Modifier,
    startIcon: (@Composable RowScope.() -> Unit)? = null,
    topDivider: Boolean = true,
    bottomDivider: Boolean = true,
    onClick: () -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .rippleClickable(onClick)
    ) {
        if (topDivider) {
            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter),
                color = AppTheme.colors.neutral100
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            startIcon?.let {
                it()
                HSpacer(12)
            }

            Text(
                text = name,
                modifier = Modifier.weight(1f),
                style = AppTheme.typography.text_12
            )

            Icon(
                painter = painterResource(Res.drawable.ic_chevron_right),
                contentDescription = null
            )
        }

        if (bottomDivider) {
            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter),
                color = AppTheme.colors.neutral100
            )
        }
    }
}

@Preview
@Composable
private fun Preview() {
    PreviewColumn {
        HorizontalButtonView(
            name = "Центр поддержки"
        ) { }

        HorizontalButtonView(
            name = "Центр поддержки",
            startIcon = {
                SupportIcon {  }
            }
        ) { }
    }
}