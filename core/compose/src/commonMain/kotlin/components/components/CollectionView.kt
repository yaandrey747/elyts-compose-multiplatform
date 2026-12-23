package components.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.layout.LazyLayout
import androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.components.buttons.ElytsTextButton
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.view_collection
import models.mock.MockData
import models.product.Product
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CollectionView(
    title: String,
    products: List<List<Product>>,
    dotSize: DotSize,
    onProductClick: (product: Product) -> Unit,
    onFavoriteProductClick: (product: Product) -> Unit,
    onViewCollectionClick: () -> Unit
) {
    val pagerState = rememberPagerState { products.size }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppTheme.dimensions.value16.dp),
            color = AppTheme.colors.neutral500,
            style = AppTheme.typography.h3
        )

        VSpacer(height = AppTheme.dimensions.value24)

        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth().wrapContentHeight(),
            contentPadding = PaddingValues(horizontal = AppTheme.dimensions.value16.dp),
            pageSpacing = AppTheme.dimensions.value16.dp,
            key = {
                products[it].firstOrNull()?.id ?: it
            }
        ) { index ->
            val item = products[index]

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                item.forEach {
                    ProductCard(
                        data = it,
                        onFavoriteClick = onFavoriteProductClick,
                        onCardClick = onProductClick
                    )
                }
            }
        }

        VSpacer(height = AppTheme.dimensions.value8)

        if (products.size > 1) {
            DotsView(
                dotSize = dotSize,
                listSize = products.size,
                currentIndex = pagerState.currentPage,
            )

            VSpacer(height = AppTheme.dimensions.value24)
        }

        ElytsTextButton(
            text = stringResource(Res.string.view_collection),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = AppTheme.dimensions.value16.dp)
        ) {
            onViewCollectionClick()
        }
    }
}

@Preview()
@Composable
private fun Preview() {
    CollectionView(
        title = "Новые поступления",
        dotSize = DotSize.Small,
        products = MockData.listProducts.chunked(2),
        onProductClick = {},
        onFavoriteProductClick = {}
    ) {

    }
}