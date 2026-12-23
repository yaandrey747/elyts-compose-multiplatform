package components.productInfoView

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import components.extensions.rippleClickable
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.ic_chevron_down
import models.ProductScreenEvent
import models.ProductScreenState
import models.ui.UiTabProductInfoItem
import org.jetbrains.compose.resources.painterResource
import shared.AppTheme

@Composable
internal fun ProductInfoView(
    expand: Boolean,
    onExpand: () -> Unit,
    state: ProductScreenState,
    eventHandler: (ProductScreenEvent) -> Unit,
) {
    val colors = AppTheme.colors
    val selectedTab = state.productInfoTabs.first { it.selected }

    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        ProductInfoTabView(
            tabs = state.productInfoTabs
        ) {
            eventHandler(ProductScreenEvent.ProductInfoTabClick(it))
        }

        Box {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp, horizontal = 32.dp)
                    .animateContentSize()
                    .then(
                        if (expand) {
                            Modifier
                                .wrapContentHeight()
                        } else {
                            Modifier
                                .height(126.dp)
                        }
                    )
            ) {
                when (selectedTab.type) {
                    UiTabProductInfoItem.TabType.Detail -> {
                        ProductInfoDetailView(state)
                    }

                    UiTabProductInfoItem.TabType.Description -> {
                        Text(
                            text = state.product.itemDescription,
                            style = AppTheme.typography.text_14
                        )
                    }

                    UiTabProductInfoItem.TabType.DeliveryAndReturn -> {
                        ProductInfoDeliveryAndReturnView(
                            state = state,
                            eventHandler = eventHandler
                        )
                    }
                }
            }

            this@Column.AnimatedVisibility(
                visible = !expand,
                modifier = Modifier
                    .align(Alignment.BottomCenter),
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                Box(
                    modifier = Modifier
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    colors.transparent,
                                    colors.transparent,
                                    colors.white
                                )
                            )
                        )
                        .height(126.dp)
                        .fillMaxWidth()
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = AppTheme.colors.white)
                .height(24.dp)
                .rippleClickable { onExpand() },
            contentAlignment = Alignment.Center
        ) {
            val rotationAngle by animateFloatAsState(targetValue = if (expand) 180f else 0f)

            Icon(
                painter = painterResource(Res.drawable.ic_chevron_down),
                contentDescription = null,
                modifier = Modifier
                    .graphicsLayer { rotationZ = rotationAngle }
                    .size(24.dp)
            )
        }
    }
}