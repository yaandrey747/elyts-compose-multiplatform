package components.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import models.mock.MockData
import models.product.Product
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
fun RecommendationView(
    title: String,
    products: List<List<Product>>,
    dotSize: DotSize,
    onProductClick: (product: Product) -> Unit,
    onFavoriteProductClick: (product: Product) -> Unit,
) {
    val pagerState = rememberPagerState { products.size }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            color = AppTheme.colors.neutral500,
            style = AppTheme.typography.h3
        )

        VSpacer(height = 16)

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp),
            verticalAlignment = Alignment.Top,
            pageSpacing = 16.dp,
            beyondViewportPageCount = pagerState.pageCount
        ) { index ->
            val item = products[index]

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Absolute.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                item.forEach { product ->
                    ProductCard(
                        data = product,
                        onFavoriteClick = onFavoriteProductClick,
                        onCardClick = onProductClick
                    )
                }
            }
        }

        VSpacer(height = 8)

        if (products.size > 1) {
            DotsView(
                dotSize = dotSize,
                listSize = products.size,
                currentIndex = pagerState.currentPage,
            )

            VSpacer(height = 28)
        }
    }
}

@Preview()
@Composable
private fun Preview() {
    RecommendationView(
        title = "Новые поступления",
        dotSize = DotSize.Small,
        products = MockData.listProducts.chunked(2),
        onProductClick = {},
        onFavoriteProductClick = {}
    )
}