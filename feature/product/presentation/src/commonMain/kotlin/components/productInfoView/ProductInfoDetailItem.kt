package components.productInfoView

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
internal fun ProductInfoDetailItem(
    title: () -> String,
    value: () -> String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(
            text = title(),
            color = AppTheme.colors.neutral200,
            textAlign = TextAlign.Left,
            style = AppTheme.typography.text_14,
        )

        HorizontalDivider(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 12.dp, vertical = 9.dp),
            thickness = 1.dp,
            color = AppTheme.colors.neutral50,
        )

        Text(
            text = value(),
            color = AppTheme.colors.neutral500,
            textAlign = TextAlign.Right,
            style = AppTheme.typography.text_14,
        )
    }
}

@Preview
@Composable
private fun Preview() {
    ProductInfoDetailItem({ "Материал" }, { "Кашемир\nКот\nBot\rrot" })
}