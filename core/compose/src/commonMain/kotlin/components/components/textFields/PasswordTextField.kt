package components.components.textFields

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.help_text_min_length_password
import elyts.core.common.generated.resources.help_text_min_one_number_password
import elyts.core.common.generated.resources.help_text_min_one_upp_char_password
import elyts.core.common.generated.resources.ic_eye_off
import elyts.core.common.generated.resources.ic_eye_on
import elyts.core.common.generated.resources.password_hint
import components.components.HSpacer
import elyts.ru.core.compose.components.textFields.TextFieldType
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
fun PasswordTextField(
    text: String,
    showCorrectInfo: Boolean,
    isMinLength: Boolean,
    isMinOneUppChar: Boolean,
    isMinOneNumber: Boolean,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    errorMessage: String? = null,
    onTextFieldStateChanged: (state: TextFieldState, type: TextFieldType) -> Unit = { _, _ -> },
    onTextChanged: (text: String) -> Unit
) {
    val isVisiblePassword = remember { mutableStateOf(false) }

    ElytsTextField(
        text = text,
        hint = stringResource(resource = Res.string.password_hint),
        textFieldModifier = modifier.height(48.dp),
        isError = isError,
        errorMessage = errorMessage,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password
        ),
        visualTransformation = if (isVisiblePassword.value) {
            VisualTransformation.None
        } else {
            PasswordVisualTransformation()
        },
        endIcon = {
            EndIcon(isVisiblePassword.value) { isVisiblePassword.value = it }
        },
        isVisibleCaptionAdditional = showCorrectInfo,
        caption = {
            if (showCorrectInfo) {
                CheckHelpersView(
                    modifier = Modifier.padding(top = 8.dp),
                    isMinLength = isMinLength,
                    isMinOneUppChar = isMinOneUppChar,
                    isMinOneNumber = isMinOneNumber
                )
            } else {
                Text(
                    text = errorMessage.orEmpty(),
                    modifier = Modifier.padding(top = 8.dp),
                    style = AppTheme.typography.text_12.copy(it.textColor)
                )
            }
        },
        onTextFieldStateChanged = { onTextFieldStateChanged(it, TextFieldType.Password) },
        onTextChanged = onTextChanged
    )
}

@Composable
fun PasswordTextField(
    text: String,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    errorMessage: String? = null,
    onTextFieldStateChanged: (state: TextFieldState, type: TextFieldType) -> Unit = { _, _ -> },
    onTextChanged: (text: String) -> Unit
) {
    val isVisiblePassword = remember { mutableStateOf(false) }

    ElytsTextField(
        text = text,
        hint = stringResource(resource = Res.string.password_hint),
        textFieldModifier = modifier.height(48.dp),
        isError = isError,
        errorMessage = errorMessage,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password
        ),
        visualTransformation = if (isVisiblePassword.value) {
            VisualTransformation.None
        } else {
            PasswordVisualTransformation()
        },
        endIcon = {
            EndIcon(isVisiblePassword.value) { isVisiblePassword.value = it }
        },
        onTextFieldStateChanged = { onTextFieldStateChanged(it, TextFieldType.Password) },
        onTextChanged = onTextChanged
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CheckHelpersView(
    modifier: Modifier = Modifier,
    isMinLength: Boolean,
    isMinOneUppChar: Boolean,
    isMinOneNumber: Boolean,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        CheckedHelper(
            isChecked = isMinLength,
            text = stringResource(resource = Res.string.help_text_min_length_password)
        )
        CheckedHelper(
            isChecked = isMinOneUppChar,
            text = stringResource(resource = Res.string.help_text_min_one_upp_char_password)
        )
        CheckedHelper(
            isChecked = isMinOneNumber,
            text = stringResource(resource = Res.string.help_text_min_one_number_password)
        )
    }
}

@Composable
private fun CheckedHelper(isChecked: Boolean, text: String) {
    Row {
        Icon(
            imageVector = if (isChecked) {
                Icons.Rounded.Check
            } else {
                Icons.Rounded.Close
            },
            contentDescription = null,
            modifier = Modifier.size(16.dp),
            tint = if (isChecked) AppTheme.colors.success else AppTheme.colors.error500
        )

        HSpacer(width = 6)

        Text(
            text = text, style = AppTheme.typography.text_12.copy(
                color = if (isChecked) AppTheme.colors.success else AppTheme.colors.error500
            )
        )
    }
}

@Composable
private fun EndIcon(isVisible: Boolean, onClick: (Boolean) -> Unit) {
    IconButton(onClick = { onClick(!isVisible) }) {
        Icon(
            painter = if (isVisible) {
                painterResource(Res.drawable.ic_eye_on)
            } else {
                painterResource(Res.drawable.ic_eye_off)
            },
            contentDescription = null
        )
    }
}

@Preview
@Composable
private fun PreviewField() {
    PasswordTextField(
        text = "",
        showCorrectInfo = true,
        isMinLength = false,
        isMinOneUppChar = false,
        isMinOneNumber = false
    ) {

    }
}

@OptIn(ExperimentalLayoutApi::class)
@Preview
@Composable
private fun PreviewHelper() {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        CheckedHelper(isChecked = true, text = "мин. 6 символов")
        CheckedHelper(isChecked = true, text = "мин. 6 символов")
        CheckedHelper(isChecked = true, text = "мин. 6 символов")
    }
}