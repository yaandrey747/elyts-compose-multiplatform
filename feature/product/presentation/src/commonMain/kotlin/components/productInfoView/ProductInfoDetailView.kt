package components.productInfoView

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import components.components.VSpacer
import models.ProductScreenState
import shared.AppTheme

@Composable
internal fun ProductInfoDetailView(
    state: ProductScreenState
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        state.product.detali.forEach {
            ProductInfoDetailItem(
                title = { it.title },
                value = { it.value.replace(",", ",\n") }
            )
        }

        state.product.measurementsOnModel?.let { measurementsEntity ->
            VSpacer(16)

            Text(
                text = measurementsEntity.titleBlock,
                style = AppTheme.typography.text_14
            )

            measurementsEntity.elements.forEach {
                ProductInfoDetailItem(
                    title = { it.title },
                    value = { it.value }
                )
            }
        }

        state.product.measurementsCharacteristics?.let { measurementsEntity ->
            VSpacer(16)

            measurementsEntity.elements.forEach {
                ProductInfoDetailItem(
                    title = { it.title },
                    value = { it.value }
                )
            }
        }

        state.product.measurementsObmer?.let { measurementsEntity ->
            VSpacer(16)

            ProductInfoDetailItem(
                title = { measurementsEntity.titleBlock },
                value = {
                    measurementsEntity.elements
                        .joinToString("\n")
                        .replace(",", "")
                }
            )
        }
    }
}