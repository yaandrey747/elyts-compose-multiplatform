package components.components.bottom_sheets

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import components.components.DotSize
import components.components.RecommendationView
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.product_screen_alternatives_products
import elyts.core.common.generated.resources.success_subscribe_product_bottom_sheet_content_first
import elyts.core.common.generated.resources.success_subscribe_product_bottom_sheet_content_new_string
import elyts.core.common.generated.resources.success_subscribe_product_bottom_sheet_content_second
import elyts.core.common.generated.resources.success_subscribe_product_bottom_sheet_title
import components.components.VSpacer
import models.mock.MockData
import models.product.Product
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuccessSubscribeProductBottomSheet(
    sheetState: SheetState,
    email: String,
    products: List<List<Product>>,
    onDismiss: () -> Unit,
    onProductClick: (Product) -> Unit,
    onFavoriteProductClick: (Product) -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RectangleShape,
        containerColor = AppTheme.colors.white,
        contentWindowInsets = { WindowInsets(0.dp, 0.dp, 0.dp, 58.dp) }
    ) {
        Text(
            text = stringResource(Res.string.success_subscribe_product_bottom_sheet_title),
            modifier = Modifier.padding(start = 16.dp),
            color = AppTheme.colors.neutral500,
            style = AppTheme.typography.h6,
        )

        VSpacer(12)

        val annotatedText = buildAnnotatedString {
            append(
                stringResource(Res.string.success_subscribe_product_bottom_sheet_content_first)
            )
            append(
                stringResource(Res.string.success_subscribe_product_bottom_sheet_content_new_string)
            )
            withStyle(
                style = SpanStyle(
                    fontWeight = FontWeight.Bold
                )
            ) {
                append(email)
            }
            append(stringResource(Res.string.success_subscribe_product_bottom_sheet_content_second))
        }

        Text(
            text = annotatedText,
            modifier = Modifier.padding(horizontal = 16.dp),
            color = AppTheme.colors.neutral500,
            style = AppTheme.typography.text_14,
        )

        VSpacer(40)

        RecommendationView(
            title = stringResource(Res.string.product_screen_alternatives_products),
            products = products,
            dotSize = DotSize.Small,
            onProductClick = onProductClick,
            onFavoriteProductClick = onFavoriteProductClick
        )

        VSpacer(45)
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
private fun SuccessSubscribeProductBottomSheetPreview() {
    SuccessSubscribeProductBottomSheet(
        sheetState = rememberModalBottomSheetState(),
        email = "shnipishnap@mail.com",
        products = MockData.listProducts.chunked(2),
        onDismiss = {}, {}, {}
    )
}