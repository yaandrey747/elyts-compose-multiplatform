package components.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import components.extensions.rippleClickable
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.product_screen_size_title
import elyts.core.common.generated.resources.product_screen_table_sizes
import models.mock.MockData
import models.product.SizeTitle
import models.product.UiProductSize
import models.product.UnitSize
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
fun SelectSizeView(
    unitSize: UnitSize,
    productSizeItems: List<UiProductSize>,
    onClickSize: (UiProductSize) -> Unit,
    onClickTableSizes: () -> Unit
) {
    Column {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            Text(
                text = stringResource(resource = Res.string.product_screen_size_title),
                style = AppTheme.typography.h6.copy(color = AppTheme.colors.neutral500)
            )

            VWSpacer(1f)

            Text(
                text = stringResource(resource = Res.string.product_screen_table_sizes),
                modifier = Modifier.rippleClickable(onClickTableSizes),
                textDecoration = TextDecoration.Underline,
                style = AppTheme.typography.text_12.copy(color = AppTheme.colors.neutral200)
            )
        }

        VSpacer(12)

        Row(
            modifier = Modifier.padding(start = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            when (unitSize) {
                is UnitSize.SingleLine -> {
                    Text(
                        text = unitSize.text,
                        textAlign = TextAlign.Center,
                        color = AppTheme.colors.neutral500,
                        style = AppTheme.typography.h6,
                    )
                }
                is UnitSize.TwoLines -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = unitSize.top,
                            textAlign = TextAlign.Center,
                            color = AppTheme.colors.neutral500,
                            style = AppTheme.typography.h6,
                        )

                        VSpacer(2)

                        Text(
                            text = unitSize.bottom,
                            textAlign = TextAlign.Center,
                            color = AppTheme.colors.neutral500,
                            style = AppTheme.typography.h6,
                        )
                    }
                }
            }

            HSpacer(12)

            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(end = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(productSizeItems) { item ->
                    SizeItemView(
                        productSize = item
                    ) { onClickSize(it) }
                }
            }
        }
    }
}

@Composable
private fun SizeItemView(
    productSize: UiProductSize,
    modifier: Modifier = Modifier,
    onClickSize: (UiProductSize) -> Unit,
) {
    val colors = AppTheme.colors
    Column(
        modifier = modifier
            .background(
                color = when {
                    productSize.subscribe && productSize.isSelected -> colors.neutral50
                    productSize.subscribe -> colors.neutral20
                    productSize.isSelected -> colors.neutral500
                    else -> colors.white
                }
            )
            .border(
                width = 1.dp,
                color = if (productSize.subscribe && productSize.isSelected) {
                    colors.neutral50
                } else {
                    colors.neutral100
                }
            )
            .rippleClickable { onClickSize(productSize) }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (val value = productSize.title) {
            is SizeTitle.SingleLine -> {
                Text(
                    text = value.text,
                    textAlign = TextAlign.Center,
                    color = when {
                        productSize.isSelected && productSize.subscribe -> colors.neutral300
                        productSize.isSelected -> colors.white
                        productSize.subscribe -> colors.neutral200
                        else -> colors.neutral500
                    },
                    style = AppTheme.typography.text_14,
                )
            }

            is SizeTitle.TwoLines -> {
                Text(
                    text = value.top,
                    textAlign = TextAlign.Center,
                    color = when {
                        productSize.isSelected && productSize.subscribe -> colors.neutral300
                        productSize.isSelected -> colors.white
                        productSize.subscribe -> colors.neutral200
                        else -> colors.neutral500
                    },
                    style = AppTheme.typography.text_14,
                )

                VSpacer(2)

                Text(
                    text = value.bottom,
                    textAlign = TextAlign.Center,
                    color = when {
                        productSize.isSelected && productSize.subscribe -> colors.neutral200
                        productSize.isSelected -> colors.white
                        productSize.subscribe -> colors.neutral200
                        else -> colors.neutral500
                    },
                    style = AppTheme.typography.text_14,
                )
            }
        }

    }
}

@Preview
@Composable
private fun PreviewSizeView() {
    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        SelectSizeView(
            unitSize = MockData.sizesTwoLines.first().unitSize,
            productSizeItems = MockData.sizesTwoLines,
            onClickSize = {},
        ) {

        }
    }
}

@Preview
@Composable
private fun PreviewSizeElement() {
    Row(
        modifier = Modifier.padding(20.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        SizeItemView(
            productSize = MockData.sizesTwoLines.first()
        ) {}

        SizeItemView(
            productSize = MockData.sizesTwoLines.first()
        ) {}
    }
}

