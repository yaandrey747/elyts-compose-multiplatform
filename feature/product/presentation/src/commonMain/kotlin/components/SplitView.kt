package components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.extensions.rippleClickable
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.ic_info
import elyts.core.common.generated.resources.ic_split_tint
import components.components.HSpacer
import models.Currency
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme
import utils.formatMoney

@Composable
internal fun SplitPriceView(
    modifier: Modifier,
    price: String,
    onInfoClick: () -> Unit,
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier
                .background(
                    color = AppTheme.colors.fillDefault900,
                    shape = RoundedCornerShape(
                        topStart = 50f,
                        bottomStart = 50f,
                        topEnd = 10f,
                        bottomEnd = 10f,
                    )
                )
                .padding(2.dp)
                .height(14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(Res.drawable.ic_split_tint),
                contentDescription = null,
                tint = AppTheme.colors.neutral
            )

            HSpacer(1)

            Text(
                text = price,
                modifier = Modifier
                    .offset(y = (-0.5).dp),
                color = AppTheme.colors.neutral,
                style = AppTheme.typography.text_12,
            )
        }

        HSpacer(3)

        Text(
            text = "x 4 Платежа в Сплит",
            modifier = Modifier
                .offset(y = (-0.5).dp),
            style = AppTheme.typography.text_12,
        )

        HSpacer(2)

        Icon(
            painter = painterResource(Res.drawable.ic_info),
            contentDescription = null,
            modifier = Modifier
                .size(16.dp)
                .rippleClickable(onInfoClick),
            tint = AppTheme.colors.neutral200,
        )
    }
}

@Preview
@Composable
private fun Preview() {
    SplitPriceView(
        modifier = Modifier.padding(horizontal = 16.dp),
        price = 43500.formatMoney(Currency.RUB)
    ) { }
}