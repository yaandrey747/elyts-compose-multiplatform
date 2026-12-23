package components.shared.horizontalPager

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
expect fun ElytsHorizontalPager(
    pageCount: Int,
    modifier: Modifier = Modifier,
    initialPage: Int = 0,
    pageSize: Dp = Dp.Unspecified,
    content: @Composable (page: Int) -> Unit
)