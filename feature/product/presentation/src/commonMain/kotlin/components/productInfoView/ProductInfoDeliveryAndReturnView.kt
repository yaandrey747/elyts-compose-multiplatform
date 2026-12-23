package components.productInfoView

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.components.buttons.NextButton
import elyts.feature.product.presentation.generated.resources.Res
import elyts.feature.product.presentation.generated.resources.product_screen_read_delivery_terms
import elyts.feature.product.presentation.generated.resources.product_screen_read_return_terms
import elyts.feature.product.presentation.generated.resources.product_screen_what_you_want_know
import components.components.VSpacer
import models.ProductScreenEvent
import models.ProductScreenState
import org.jetbrains.compose.resources.stringResource
import shared.AppTheme

@Composable
internal fun ProductInfoDeliveryAndReturnView(
    state: ProductScreenState,
    eventHandler: (ProductScreenEvent) -> Unit,
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        if (state.product.deliveryDescriptionTab != null) {
            ProductDeliveryAndReturnItem(state.product.deliveryDescriptionTab)
        }

        if (state.product.returnDescriptionTab != null) {
            ProductDeliveryAndReturnItem(state.product.returnDescriptionTab)
        }

        Column {
            Text(
                text = stringResource(Res.string.product_screen_what_you_want_know),
                style = AppTheme.typography.text_14
            )

            VSpacer(16)

            NextButton(
                title = { stringResource(Res.string.product_screen_read_delivery_terms) },
                modifier = Modifier.fillMaxWidth()
            ) {
                eventHandler(ProductScreenEvent.ReadDeliveryTermsClick)
            }

            NextButton(
                title = { stringResource(Res.string.product_screen_read_return_terms) },
                modifier = Modifier.fillMaxWidth()
            ) {
                eventHandler(ProductScreenEvent.ReadReturnTermsClick)
            }
        }
    }
}