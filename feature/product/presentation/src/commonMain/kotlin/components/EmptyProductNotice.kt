package components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.ic_info
import elyts.core.common.generated.resources.product_screen_product_is_empty
import components.components.HSpacer
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
internal fun EmptyProductNotice() {
    Box(
        modifier = Modifier
            .background(color = AppTheme.colors.white)
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .background(color = AppTheme.colors.neutral50)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(Res.drawable.ic_info),
                contentDescription = null
            )

            HSpacer(8)

            Text(
                text = stringResource(Res.string.product_screen_product_is_empty),
                style = AppTheme.typography.text_14
            )
        }
    }
}

@Preview
@Composable
private fun Preview() {
    EmptyProductNotice()
}