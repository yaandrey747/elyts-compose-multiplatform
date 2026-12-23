package components.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

sealed class DotSize(val size: Dp) {
    data object Small: DotSize(6.dp)
    data object Medium: DotSize(8.dp)
}

@Composable
fun DotsView(
    modifier: Modifier = Modifier,
    dotSize: DotSize,
    listSize: Int,
    currentIndex: Int
) {
    var countDots = List(listSize) {
        Pair(it, it == currentIndex)
    }

    LaunchedEffect(key1 = currentIndex) {
        countDots = countDots.map {
            it.copy(second = it.first == currentIndex)
        }
    }

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        countDots.forEach { pair ->
            val cornerRadius = animateDpAsState(
                targetValue = getRadius(isSelected = pair.second),
                animationSpec = tween(durationMillis = 400, easing = LinearEasing),
                label = ""
            )
            val colorState = animateColorAsState(
                targetValue = getColor(isSelected = pair.second),
                animationSpec = tween(durationMillis = 400, easing = LinearEasing),
                label = ""
            )

            Box(
                modifier = modifier
                    .size(dotSize.size)
                    .background(
                        color = colorState.value,
                        shape = RoundedCornerShape(cornerRadius.value)
                    )
            )
        }
    }
}

@Composable
private fun getColor(isSelected: Boolean): Color {
    return if (isSelected) {
        AppTheme.colors.neutral500
    } else {
        AppTheme.colors.neutral100
    }
}

private fun getRadius(isSelected: Boolean): Dp {
    return if (isSelected) {
        0.dp
    } else {
        50.dp
    }
}

@Preview
@Composable
private fun PreviewDots() {
    val selectedIndex = remember {
        mutableIntStateOf(0)
    }

    Box(modifier = Modifier.size(200.dp), contentAlignment = Alignment.Center) {
        DotsView(
            listSize = 8,
            dotSize = DotSize.Small,
            currentIndex = selectedIndex.value,
        )
    }

    Row {
        Button(onClick = { selectedIndex.value -= 1 }) {
            Text(text = "-")
        }

        Button(onClick = { selectedIndex.value += 1 }) {
            Text(text = "+")
        }
    }

}