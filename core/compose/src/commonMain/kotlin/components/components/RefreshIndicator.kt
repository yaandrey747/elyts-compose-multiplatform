package components.components

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.pulltorefresh.PullToRefreshState
import androidx.compose.material3.pulltorefresh.pullToRefreshIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import shared.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun RefreshIndicator(
    state: PullToRefreshState,
    isRefreshing: Boolean,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .pullToRefreshIndicator(
                state = state,
                isRefreshing = isRefreshing,
                containerColor = AppTheme.colors.transparent,
                threshold = 100.dp,
                elevation = 0.dp
            ),
        contentAlignment = Alignment.Center
    ) {
        Crossfade(
            targetState = isRefreshing,
            animationSpec = tween(durationMillis = 100), label = ""
        ) { refreshing ->
            if (refreshing) {
                CircularProgressIndicator(
                    modifier = Modifier.size(48.dp),
                    color = AppTheme.colors.primary500,
                    strokeWidth = 4.dp,
                    trackColor = AppTheme.colors.transparent
                )
            } else {
                CircularProgressIndicator(
                    progress = { state.distanceFraction },
                    color = AppTheme.colors.primary500,
                    strokeWidth = 4.dp,
                    trackColor = AppTheme.colors.transparent
                )
            }
        }
    }
}