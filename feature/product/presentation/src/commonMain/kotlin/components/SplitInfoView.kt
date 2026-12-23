package components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.ic_bag_split
import elyts.core.common.generated.resources.ic_pay_logo
import elyts.core.common.generated.resources.ic_split_success
import elyts.core.common.generated.resources.ic_split_tint
import elyts.core.common.generated.resources.product_screen_split_activate
import elyts.core.common.generated.resources.product_screen_split_bag
import elyts.core.common.generated.resources.product_screen_split_pay
import elyts.core.common.generated.resources.product_screen_split_success
import components.components.HSpacer
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
internal fun SplitInfoView(
    modifier: Modifier,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
        ) {
            Image(
                painter = painterResource(Res.drawable.ic_bag_split),
                modifier = Modifier.width(76.75.dp),
                contentDescription = null,
            )

            HSpacer(12)

            Image(
                painter = painterResource(Res.drawable.ic_pay_logo),
                modifier = Modifier.width(76.75.dp),
                contentDescription = null,
            )

            HSpacer(12)

            Image(
                painter = painterResource(Res.drawable.ic_split_tint),
                modifier = Modifier.width(76.75.dp),
                contentDescription = null,
            )

            HSpacer(12)

            Image(
                painter = painterResource(Res.drawable.ic_split_success),
                modifier = Modifier.width(76.75.dp),
                contentDescription = null,
            )
        }
        Row(
            modifier = modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
        ) {

            Text(
                text = stringResource(Res.string.product_screen_split_bag),
                modifier = Modifier.width(76.75.dp),
                style = AppTheme.typography.text_10,
                textAlign = TextAlign.Center,
            )

            Divider()

            Text(
                text = stringResource(Res.string.product_screen_split_pay),
                modifier = Modifier.width(76.75.dp),
                style = AppTheme.typography.text_10,
                textAlign = TextAlign.Center,
            )

            Divider()

            Text(
                text = stringResource(Res.string.product_screen_split_activate),
                modifier = Modifier.width(76.75.dp),
                style = AppTheme.typography.text_10,
                textAlign = TextAlign.Center,
            )

            Divider()

            Text(
                text = stringResource(Res.string.product_screen_split_success),
                modifier = Modifier.width(76.75.dp),
                style = AppTheme.typography.text_10,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun Divider(modifier: Modifier = Modifier) {
    HorizontalDivider(
        modifier = modifier
            .padding(top = 20.dp)
            .width(12.dp)
            .height(1.dp),
        color = AppTheme.colors.neutral100,
    )
}

@Preview
@Composable
private fun PreviewInfo() {
    SplitInfoView(Modifier.padding(horizontal = 16.dp))
}