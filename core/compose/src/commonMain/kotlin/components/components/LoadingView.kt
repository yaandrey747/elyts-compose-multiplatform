package components.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import shared.AppTheme

@Composable
fun BoxScope.LoadingView(
    isLoading: Boolean,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = isLoading,
        modifier = modifier
            .align(Alignment.Center),
        enter = fadeIn(animationSpec = tween(500)),
        exit = fadeOut(animationSpec = tween(500))
    ) {
        CircularProgressIndicator(
            modifier = Modifier.size(48.dp),
            color = AppTheme.colors.primary500,
            strokeWidth = 4.dp,
            trackColor = AppTheme.colors.transparent,
            strokeCap = StrokeCap.Square
        )
    }
}

@Composable
fun LoadingView(
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        CircularProgressIndicator(
            modifier = Modifier.size(48.dp),
            color = AppTheme.colors.primary500,
            strokeWidth = 4.dp,
            trackColor = AppTheme.colors.transparent,
            strokeCap = StrokeCap.Square
        )
    }
}