package presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import components.extensions.rippleClickable
import domain.models.Banner
import presentation.models.HomeScreenEvent
import shared.AppTheme
import shared.LocalScreenSize

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BottomBannersView(
    modifier: Modifier = Modifier,
    list: List<Banner>,
    eventHandler: (HomeScreenEvent) -> Unit
) {
    val density = LocalDensity.current
    val localScreenSize = LocalScreenSize.current
    val screenWidth = with(density) { localScreenSize.value.width.toDp() }
    val bannerWidth = ((screenWidth.value - AppTheme.dimensions.value48) / AppTheme.dimensions.value2)

    Column(
        modifier = modifier
    ) {
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(AppTheme.dimensions.value16.dp),
            verticalArrangement = Arrangement.spacedBy(AppTheme.dimensions.value16.dp),
        ) {
            list.forEachIndexed { index, banner ->
                BannerView(
                    modifier = Modifier
                        .then(
                            if (index == 0) {
                                Modifier
                                    .fillMaxWidth()
                                    .height(bannerWidth.dp)
                            } else {
                                Modifier.size(bannerWidth.dp)
                            }
                        ),
                    imageUrl = banner.imageUrl,
                ) {
                    eventHandler(HomeScreenEvent.BannerClick(banner))
                }
            }
        }
    }
}

@Composable
private fun BannerView(
    modifier: Modifier,
    imageUrl: String,
    onClick: () -> Unit
) {
    AsyncImage(
        model = imageUrl,
        modifier = modifier
            .fillMaxSize()
            .rippleClickable(onClick),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        alignment = Alignment.Center
    )
}