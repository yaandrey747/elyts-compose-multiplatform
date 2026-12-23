package components.components.checkBox

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.extensions.modifyIf
import components.extensions.rippleClickable
import components.components.VSpacer
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
fun ElytsCheckBoxText(
    checked: Boolean,
    text: String,
    onChecked: (Boolean) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(space = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ElytsCheckBox(checked = checked, onChecked = onChecked)

        Text(
            text = text,
            style = AppTheme.typography.text_12
        )
    }
}

@Composable
fun ElytsCheckBox(
    checked: Boolean,
    onChecked: (Boolean) -> Unit
) {
    val colors = AppTheme.colors

    Box(
        modifier = Modifier
            .size(size = 24.dp)
            .padding(all = 4.dp)
            .border(width = 1.dp, color = colors.neutral500)
            .modifyIf(condition = checked) {
                then(
                    Modifier
                        .padding(all = 3.dp)
                        .background(color = colors.primary500)
                )
            }
            .rippleClickable { onChecked(!checked) }
    )
}

@Preview
@Composable
private fun PreviewCustomCheckBox() {
    Column {
        ElytsCheckBox(true) { }

        VSpacer(16)

        ElytsCheckBox(false) { }
    }
}

@Preview
@Composable
private fun Preview() {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ElytsCheckBoxText(
            checked = false,
            text = "Получать уведомления о новинках и скидках"
        ) {

        }

        ElytsCheckBoxText(
            checked = true,
            text = "Получать уведомления о новинках и скидках"
        ) {

        }
    }
}