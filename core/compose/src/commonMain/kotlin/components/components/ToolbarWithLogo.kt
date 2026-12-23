package components.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.ic_bag
import elyts.core.common.generated.resources.ic_search
import elyts.core.common.generated.resources.new_logo
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
fun ToolbarWithLogo(
    modifier: Modifier = Modifier,
    navigationIcon: @Composable BoxScope.() -> Unit = {},
    rightIcons: @Composable RowScope.() -> Unit = {}
) {
    Box(
        modifier = modifier
            .height(48.dp)
            .fillMaxWidth(),
    ) {
        navigationIcon()

        Image(
            painter = painterResource(resource = Res.drawable.new_logo),
            contentDescription = null,
            modifier = Modifier.align(Alignment.Center)
        )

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
    ToolbarWithLogo(
        modifier = Modifier.padding(end = 12.dp)
    ) {
        IconButton(onClick = { }) {
            Icon(
                painter = painterResource(resource = Res.drawable.ic_search),
                contentDescription = null
            )
        }

        BadgedBox(
            badge = {
                Box(
                    modifier = Modifier
                        .padding(end = 6.dp, top = 12.dp)
                        .background(AppTheme.colors.primary500)
                        .padding(horizontal = 4.dp, vertical = 1.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "4",
                        color = AppTheme.colors.white,
                        style = AppTheme.typography.caption_10
                    )
                }
            },
            modifier = Modifier,
            content = {
                IconButton(onClick = { }) {
                    Icon(
                        painter = painterResource(resource = Res.drawable.ic_bag),
                        contentDescription = null
                    )
                }
            }
        )

    }
}