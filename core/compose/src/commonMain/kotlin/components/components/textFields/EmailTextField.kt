package components.components.textFields

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import components.components.preview.PreviewColumn
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.email_hint
import elyts.ru.core.compose.components.textFields.TextFieldType
import org.jetbrains.compose.resources.stringResource
import shared.AppTheme

@Composable
fun EmailTextField(
    text: String,
    captionFieldModifier: Modifier = Modifier,
    textFieldModifier: Modifier = Modifier,
    isError: Boolean = false,
    errorMessage: String? = null,
    onTextFieldStateChanged: (state: TextFieldState, type: TextFieldType) -> Unit = { _, _ -> },
    onTextChanged: (text: String) -> Unit
) {
    ElytsTextField(
        text = text,
        hint = stringResource(resource = Res.string.email_hint),
        captionModifier = captionFieldModifier,
        textFieldModifier = textFieldModifier.height(48.dp),
        isError = isError,
        errorMessage = errorMessage,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Email
        ),
        caption = {
            Text(
                text = errorMessage.orEmpty(),
                modifier = Modifier.padding(top = 8.dp),
                style = AppTheme.typography.text_12.copy(it.textColor)
            )
        },
        onTextFieldStateChanged = { onTextFieldStateChanged(it, TextFieldType.Email) },
        onTextChanged = onTextChanged
    )
}

@Composable
private fun Preview() {
    PreviewColumn {
        EmailTextField(
            text = "",
            textFieldModifier = Modifier.fillMaxWidth(),
            errorMessage = null
        ) { }

        EmailTextField(
            text = "123124234",
            textFieldModifier = Modifier.fillMaxWidth(),
            errorMessage = "Неправильно введен email"
        ) { }
    }
}