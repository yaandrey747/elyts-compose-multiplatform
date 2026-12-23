package presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import components.components.DotSize
import components.components.DotsView
import components.components.VSpacer
import components.extensions.rippleClickable
import domain.models.Banner
import shared.AppTheme

@Composable
fun BannerHorizontalView(
    banners: List<Banner>,
    onBannerClick: (banner: Banner) -> Unit
) {
    val state = rememberPagerState { banners.size }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HorizontalPager(
            state = state,
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            contentPadding = PaddingValues(horizontal = AppTheme.dimensions.value16.dp),
            pageSpacing = AppTheme.dimensions.value16.dp,
            key = { banners[it].id }
        ) { index ->
            val item = banners[index]

            AsyncImage(
                model = item.imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .rippleClickable { onBannerClick(item) },
                contentScale = ContentScale.FillWidth,
                alignment = Alignment.BottomCenter,
            )
        }

        VSpacer(height = AppTheme.dimensions.value24)

        DotsView(
            dotSize = DotSize.Medium,
            listSize = banners.size,
            currentIndex = state.currentPage
        )
    }
}