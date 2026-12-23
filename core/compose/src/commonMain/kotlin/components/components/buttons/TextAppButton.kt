package components.components.buttons

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import components.components.HSpacer
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
fun ElytsTextButton(
    text: String,
    modifier: Modifier = Modifier,
    startIcon: (@Composable RowScope.() -> Unit)? = {},
    endIcon: (@Composable RowScope.() -> Unit)? = {},
    onClick: () -> Unit
) {
    TextButton(
        onClick = onClick,
        modifier = modifier
            .then(
                Modifier
                    .height(48.dp)
            ),
        shape = RectangleShape,
        colors = ButtonDefaults.textButtonColors(
            contentColor = AppTheme.colors.neutral500
        ),
        border = BorderStroke(1.dp, AppTheme.colors.neutral100)
    ) {

        startIcon?.let {
            it()

            HSpacer(12)
        }
        Text(
            text = text,
            style = AppTheme.typography.button
        )

        endIcon?.let {
            HSpacer(12)

            it()
        }
    }
}

@Preview
@Composable
private fun Preview() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        ElytsTextButton(text = "Смотреть коллекцию", modifier = Modifier.width(328.dp)) {

        }
    }
}