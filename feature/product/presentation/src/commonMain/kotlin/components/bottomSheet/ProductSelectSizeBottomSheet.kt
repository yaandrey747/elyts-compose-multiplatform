package components.bottomSheet

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import components.components.SelectSizeView
import components.components.buttons.ElytsFilledButton
import components.components.buttons.ElytsTextButton
import elyts.core.common.generated.resources.ic_arrow_right
import elyts.core.common.generated.resources.ic_notification_on
import elyts.core.common.generated.resources.product_screen_add_product_to_basket
import elyts.core.common.generated.resources.product_screen_product_in_basket
import elyts.core.common.generated.resources.product_screen_select_size_title
import elyts.feature.product.presentation.generated.resources.Res
import elyts.feature.product.presentation.generated.resources.subscribe_to_notice
import components.components.VSpacer
import models.ProductScreenEvent
import models.ProductScreenState
import models.mock.MockData
import models.product.UiProductSize
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme
import elyts.core.common.generated.resources.Res as ResCommon

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun ProductSelectSizeBottomSheet(
    sheetState: SheetState,
    onDismiss: () -> Unit,
    productStatus: ProductScreenState.ProductStatus,
    isVisibleButtonToBasket: Boolean,
    selectSize: UiProductSize?,
    sizes: List<UiProductSize>,
    eventHandler: (ProductScreenEvent) -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RectangleShape,
        containerColor = AppTheme.colors.white,
        contentWindowInsets = { WindowInsets(0.dp, 0.dp, 0.dp, 66.dp) }
    ) {
        Text(
            text = stringResource(ResCommon.string.product_screen_select_size_title),
            modifier = Modifier.padding(start = 16.dp),
            style = AppTheme.typography.h5
        )

        VSpacer(12)

        SelectSizeView(
            unitSize = sizes.first().unitSize,
            productSizeItems = sizes,
            onClickSize = {
                eventHandler(ProductScreenEvent.SelectSizeFromDialogClick(it))
            },
            onClickTableSizes = {
                eventHandler(ProductScreenEvent.TableSizesClick)
            },
        )

        VSpacer(20)

        if (isVisibleButtonToBasket) {
            AnimatedContent(
                targetState = productStatus,
                transitionSpec = {
                    slideInVertically { height -> height } + fadeIn() togetherWith
                            slideOutVertically { height -> -height } + fadeOut()
                }
            ) { targetState ->
                when (targetState) {
                    ProductScreenState.ProductStatus.ProductInBasket -> {
                        ElytsFilledButton(
                            text = stringResource(ResCommon.string.product_screen_product_in_basket),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            endIcon = {
                                Icon(
                                    painter = painterResource(ResCommon.drawable.ic_arrow_right),
                                    contentDescription = null,
                                    tint = it
                                )
                            }
                        ) {
                            eventHandler(ProductScreenEvent.NavigateToBasket)
                        }
                    }

                    ProductScreenState.ProductStatus.SubscribeProduct -> {
                        ElytsTextButton(
                            text = stringResource(Res.string.subscribe_to_notice),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            startIcon = {
                                Icon(
                                    painter = painterResource(ResCommon.drawable.ic_notification_on),
                                    contentDescription = null,
                                    tint = AppTheme.colors.neutral500
                                )
                            }
                        ) {
                            eventHandler(ProductScreenEvent.SubscribeOnNotice)
                        }
                    }

                    else -> {
                        ElytsFilledButton(
                            text = stringResource(ResCommon.string.product_screen_add_product_to_basket),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            enabled = selectSize != null
                        ) {
                            eventHandler(ProductScreenEvent.AddToBasketFromSelectSizeDialogClick)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
private fun Preview() {
    ProductSelectSizeBottomSheet(
        onDismiss = {},
        sheetState = rememberModalBottomSheetState(),
        isVisibleButtonToBasket = true,
        productStatus = ProductScreenState.ProductStatus.Default,
        selectSize = null,
        sizes = MockData.sizesTwoLines,
    ) {}

}