package components.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons.AutoMirrored
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
fun ElytsToolbar(
    title: String,
    subtitle: String = "",
    modifier: Modifier = Modifier,
    navigationIcon: @Composable () -> Unit = {},
    rightIcons: @Composable RowScope.() -> Unit = {}
) {
    Box(
        modifier = modifier
            .height(48.dp)
            .fillMaxWidth()
    ) {
        navigationIcon()

        AnimatedVisibility(
            visible = title.isNotBlank(),
            modifier = Modifier.align(Alignment.Center),
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = title,
                    modifier = Modifier,
                    color = AppTheme.colors.black,
                    style = AppTheme.typography.h5
                )

                if (subtitle.isNotBlank()) {
                    VSpacer(2)

                    Text(
                        text = subtitle,
                        modifier = Modifier,
                        color = AppTheme.colors.neutral300,
                        style = AppTheme.typography.text_12
                    )
                }
            }
        }

        Row(
            modifier = Modifier.align(Alignment.CenterEnd),
        ) {
            rightIcons()
        }
    }
}

@Preview
@Composable
private fun PreviewToolbar() {
    ElytsToolbar(
        title = "elyts blog",
        modifier = Modifier.background(color = Color.White),
        navigationIcon = {
            IconButton(onClick = {}) {
                Icon(
                    imageVector = AutoMirrored.Rounded.ArrowBack,
                    contentDescription = null
                )
            }
        }
    )
}