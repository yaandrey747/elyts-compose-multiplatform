package components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.components.price.DiscountPrice
import components.components.price.Discounts
import components.components.price.Price
import components.components.price.PriceLine
import elyts.feature.product.presentation.generated.resources.Res
import elyts.feature.product.presentation.generated.resources.product_screen_cashback_text
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
internal fun PriceView(
    modifier: Modifier = Modifier,
    isDiscount: Boolean,
    price: String,
    discountPrice: String,
    discountList: List<String>,
    cashback: String,
    discountText: String,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        if (isDiscount) {
            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                DiscountPrice(discountPrice)
                Discounts(discountList)
                PriceLine(price)
            }
        } else {
            Price(price)
        }

        if (cashback.isNotBlank()) {
            Text(
                text = stringResource(Res.string.product_screen_cashback_text, cashback),
                color = AppTheme.colors.neutral300,
                style = AppTheme.typography.text_12,
            )
        }

        if (discountText.isNotBlank()) {
            Text(
                text = discountText,
                color = AppTheme.colors.neutral200,
                style = AppTheme.typography.text_12,
            )
        }
    }
}

@Preview
@Composable
private fun Preview() {
    PriceView(
        price = "1 440 000 ₽",
        isDiscount = true,
        discountPrice = "1 152 720 ₽",
        discountList = listOf("(-35%), (-25%)"),
        cashback = "17 908 ₽ ",
        discountText = "-3% при оплате онлайн"
    )
}