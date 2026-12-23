package components.components.textFields

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import elyts.ru.core.compose.components.textFields.TextFieldType
import shared.AppTheme

@Composable
fun DefaultTextField(
    text: String,
    placeholder: String,
    isError: Boolean = false,
    textFieldModifier: Modifier = Modifier,
    captionModifier: Modifier = Modifier,
    errorMessage: String? = null,
    onTextFieldStateChanged: (state: TextFieldState, type: TextFieldType) -> Unit = { _, _ -> },
    onTextChanged: (text: String) -> Unit
) {
    ElytsTextField(
        text = text,
        hint = placeholder,
        isError = isError,
        textFieldModifier = textFieldModifier,
        captionModifier = captionModifier,
        errorMessage = errorMessage,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Text
        ),
        caption = {
            Text(
                text = errorMessage.orEmpty(),
                modifier = Modifier.padding(top = 8.dp),
                style = AppTheme.typography.text_12.copy(it.textColor)
            )
        },
        onTextFieldStateChanged = { onTextFieldStateChanged(it, TextFieldType.Default) },
        onTextChanged = onTextChanged
    )
}