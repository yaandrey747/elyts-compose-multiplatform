package components.components.buttons

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.extensions.rippleClickable
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.ic_arrow_next
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
fun NextButton(
    title: @Composable  () -> String,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Row(
        modifier = modifier
            .rippleClickable(onClick)
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title(),
            modifier = Modifier.weight(1f),
            style = AppTheme.typography.button_xs,
            color = AppTheme.colors.primary500
        )

        Icon(
            painter = painterResource(Res.drawable.ic_arrow_next),
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = AppTheme.colors.primary500,
        )
    }
}

@Preview
@Composable
private fun Preview() {
    NextButton(
        { "Читать условия доставки" }, Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 16.dp
            )
    ) { }
}