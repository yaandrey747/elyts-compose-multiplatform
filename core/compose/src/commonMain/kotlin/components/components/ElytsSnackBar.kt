package components.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.components.buttons.ElytsFilledButton
import components.components.preview.PreviewColumn
import kotlinx.coroutines.delay
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
fun ElytsSnackBar(
    show: Boolean,
    modifier: Modifier = Modifier,
    text: String
) {
    AnimatedVisibility(
        visible = show,
        modifier = modifier,
        enter = slideInVertically(
            initialOffsetY = {
                it / 2
            }
        ) + fadeIn(),
        exit = slideOutVertically(
            targetOffsetY = {
                it / 2
            }
        ) + fadeOut(),
    ) {
        Box(
            modifier = Modifier
                .background(color = AppTheme.colors.primary500)
                .fillMaxWidth()
                .height(48.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                style = AppTheme.typography.h5
            )
        }
    }
}

@Preview
@Composable
private fun PreviewSnackBar() {
    ElytsSnackBar(
        show = true,
        modifier = Modifier,
        text = "TODO()"
    )
}

@Preview
@Composable
private fun PreviewTemp() {
    var isShow by remember { mutableStateOf(false) }

    LaunchedEffect(isShow) {
        if (isShow) {
            delay(1000)
            isShow = false
        }
    }

    Box {
        PreviewColumn {
            ElytsFilledButton(
                text = "Показать уведомление",
                Modifier.wrapContentHeight()
            ) { isShow = true }
        }

        ElytsSnackBar(
            show = isShow,
            modifier = Modifier.align(Alignment.BottomCenter),
            text = "Код скопирован"
        )
    }
}