package components.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import components.extensions.rippleClickable
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.ic_heart
import elyts.core.common.generated.resources.ic_heart_filled_l
import models.Currency
import models.product.Product
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme
import utils.formatMoney
import utils.getPercentFormatted

@Composable
fun ProductCard(
    data: Product,
    modifier: Modifier = Modifier,
    onFavoriteClick: (product: Product) -> Unit,
    onCardClick: (product: Product) -> Unit
) {
    Column(
        modifier = modifier
            .width(164.dp)
            .wrapContentHeight()
            .rippleClickable { onCardClick(data) },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(231.dp)
        ) {
            AsyncImage(
                model = data.imageUrl,
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                alignment = Alignment.Center
            )

            IconButton(
                onClick = { onFavoriteClick(data) },
                modifier = Modifier.align(Alignment.TopEnd)
            ) {
                val animateColor = animateColorAsState(
                    targetValue = if (data.isFavorite) {
                        AppTheme.colors.primary500
                    } else {
                        AppTheme.colors.neutral500
                    }, label = ""
                )

                Icon(
                    painter = painterResource(
                        resource = if (data.isFavorite) {
                            Res.drawable.ic_heart_filled_l
                        } else {
                            Res.drawable.ic_heart
                        }
                    ),
                    tint = animateColor.value,
                    contentDescription = null
                )
            }
        }

        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            if (data.fashionYear.isNotBlank()) {
                Text(
                    text = data.fashionYear,
                    color = AppTheme.colors.neutral200,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    style = AppTheme.typography.text_12
                )
            }

            Text(
                text = data.title,
                color = AppTheme.colors.neutral500,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                style = AppTheme.typography.h6
            )

            Text(
                text = data.model,
                color = AppTheme.colors.neutral300,
                textAlign = TextAlign.Center,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                style = AppTheme.typography.text_12
            )

            if (data.isDiscount) {
                Text(
                    text = data.discountPrice.formatMoney(data.currency),
                    color = AppTheme.colors.neutral500,
                    textAlign = TextAlign.Center,
                    style = AppTheme.typography.text_14
                )
            } else {
                Text(
                    text = data.price.formatMoney(data.currency),
                    color = AppTheme.colors.neutral500,
                    textAlign = TextAlign.Center,
                    style = AppTheme.typography.text_14
                )
            }


            if (data.isDiscount) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = data.discount.firstOrNull()?.getPercentFormatted().orEmpty(),
                        color = AppTheme.colors.error500,
                        style = AppTheme.typography.text_14
                    )

                    Text(
                        text = data.price.formatMoney(data.currency),
                        color = AppTheme.colors.error500,
                        textDecoration = TextDecoration.LineThrough,
                        style = AppTheme.typography.text_14
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun PreviewProductCard() {
    var isFavoriteState by remember {
        mutableStateOf(false)
    }

    ProductCard(
        data = Product(
            id = "123",
            title = "AMBERCROMBIE FITCH",
            cashback = 200.0,
            code = "123124",
            currency = Currency.RUB,
            discount = listOf(
                10.0
            ),
            discountPrice = 1200000.0,
            fashionYear = "Весна-лето 2024",
            imageUrl = "",
            imagesUrls = listOf(
                "", "", ""
            ),
            isAvailableToBuy = false,
            isFavorite = isFavoriteState,
            model = "Джинсы с искусственными потертостями",
            price = 1000000.0,
            sizes = emptyList(),
            isDiscount = true
        ),
        onFavoriteClick = { isFavoriteState = !isFavoriteState },
        onCardClick = {}
    )
}