package components.components.textFields

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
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
import elyts.core.common.generated.resources.confirmed_password_hint
import elyts.core.common.generated.resources.ic_eye_off
import elyts.core.common.generated.resources.ic_eye_on
import elyts.ru.core.compose.components.textFields.TextFieldType
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import shared.AppTheme

@Composable
fun PasswordConfirmedTextField(
    text: String,
    modifier: Modifier = Modifier,
    errorMessage: String? = null,
    onTextFieldStateChanged: (state: TextFieldState, type: TextFieldType) -> Unit = { _, _ -> },
    onTextChanged: (text: String) -> Unit
) {
    val isVisiblePassword = remember {
        mutableStateOf(false)
    }

    ElytsTextField(
        text = text,
        hint = stringResource(resource = Res.string.confirmed_password_hint),
        errorMessage = errorMessage,
        textFieldModifier = modifier.height(48.dp),
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password
        ),
        visualTransformation = if (isVisiblePassword.value) {
            VisualTransformation.None
        } else {
            PasswordVisualTransformation()
        },
        endIcon = {
            IconButton(onClick = { isVisiblePassword.value = !isVisiblePassword.value }) {
                Icon(
                    painter = if (isVisiblePassword.value) {
                        painterResource(Res.drawable.ic_eye_on)
                    } else {
                        painterResource(Res.drawable.ic_eye_off)
                    },
                    contentDescription = null
                )
            }
        },
        caption = {
            errorMessage?.let { error ->
                Text(
                    text = error,
                    modifier = Modifier.padding(top = 8.dp),
                    style = AppTheme.typography.text_12.copy(it.textColor)
                )
            }
        },
        onTextFieldStateChanged = { onTextFieldStateChanged(it, TextFieldType.PasswordConfirmed) },
        onTextChanged = onTextChanged
    )
}