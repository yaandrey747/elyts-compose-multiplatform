package components.bottomSheet

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import components.components.buttons.ElytsFilledButton
import components.components.buttons.ElytsTextButton
import components.components.price.DiscountPrice
import components.components.price.Discounts
import components.components.price.Price
import components.components.price.PriceLine
import elyts.feature.product.presentation.generated.resources.Res
import elyts.feature.product.presentation.generated.resources.product_screen_added_to_basket_title
import elyts.feature.product.presentation.generated.resources.product_screen_continue_shopping
import elyts.feature.product.presentation.generated.resources.product_screen_go_to_basket
import elyts.feature.product.presentation.generated.resources.product_screen_size
import components.components.HSpacer
import components.components.VSpacer
import models.mock.MockData
import models.ui.UiProductDetail
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme
import utils.discountListMapToStr
import utils.formatMoney

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SuccessAddToBasketBottomSheet(
    productDetail: UiProductDetail,
    sheetState: SheetState,
    onDismiss: () -> Unit,
    onNavigateToBasketClick: () -> Unit,
    onContinueShoppingClick: () -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RectangleShape,
        containerColor = AppTheme.colors.white,
        contentWindowInsets = { WindowInsets(16.dp, 0.dp, 16.dp, 42.dp) }
    ) {
        Text(
            text = stringResource(Res.string.product_screen_added_to_basket_title),
            style = AppTheme.typography.h4
        )

        VSpacer(16)

        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            AsyncImage(
                model = productDetail.imagesUrls.firstOrNull().orEmpty(),
                contentDescription = null,
                modifier = Modifier
                    .width(64.dp)
                    .height(93.dp),
                contentScale = ContentScale.FillWidth,
            )

            HSpacer(16)

            Column {
                Text(
                    text = productDetail.brand,
                    style = AppTheme.typography.h6
                )

                VSpacer(4)

                Text(
                    text = productDetail.model,
                    style = AppTheme.typography.text_12
                )

                val size = productDetail.sizes?.firstOrNull()?.title?.toString()

                size?.let {
                    VSpacer(4)

                    Text(
                        text = stringResource(Res.string.product_screen_size, it),
                        style = AppTheme.typography.text_12
                    )
                }

                VSpacer(12)

                if (productDetail.discountList.isNotEmpty()) {
                    Row(
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        DiscountPrice(productDetail.discountPrice.formatMoney(productDetail.currency))
                        Discounts(discountListMapToStr(productDetail.discountList))
                        PriceLine(productDetail.price.formatMoney(productDetail.currency))
                    }
                } else {
                    Price(productDetail.price.formatMoney(productDetail.currency))
                }
            }
        }

        VSpacer(20)

        ElytsFilledButton(
            text = stringResource(Res.string.product_screen_go_to_basket),
            modifier = Modifier.fillMaxWidth()
        ) {
            onNavigateToBasketClick()
        }

        VSpacer(8)

        ElytsTextButton(
            text = stringResource(Res.string.product_screen_continue_shopping),
            modifier = Modifier.fillMaxWidth()
        ) {
            onContinueShoppingClick()
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
private fun Preview() {
    SuccessAddToBasketBottomSheet(
        productDetail = UiProductDetail.Empty.copy(
            price = MockData.price().toDouble(),
            brand = "FABIO GAVAZZI",
            model = "Парка-трансформер из кашемира и шерсти с отделкой из меха соболя",
            sizes = MockData.sizesTwoLines
        ),
        sheetState = rememberModalBottomSheetState(),
        onDismiss = {},
        onNavigateToBasketClick = {},
        onContinueShoppingClick = {}
    )
}