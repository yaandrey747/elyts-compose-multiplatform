package components.components.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import elyts.core.common.generated.resources.Res
import components.components.buttons.ElytsTextButton
import elyts.core.common.generated.resources.good
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
fun ElytsAlertDialog(
    title: String,
    textButton: String? = null,
    onDismiss: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss
    ) {
        Column(
            modifier = Modifier
                .background(color = AppTheme.colors.white)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = title,
                textAlign = TextAlign.Center,
                style = AppTheme.typography.h5
            )

            ElytsTextButton(
                text = textButton ?: stringResource(Res.string.good)
            ) { onDismiss() }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    ElytsAlertDialog("Мы отправили новый пароль на E-mail") { }
}