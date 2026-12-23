package components.components.textFields

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.phone_hint
import elyts.ru.core.compose.components.textFields.TextFieldType
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

private const val MASK: String = "+7 (___) ___-__-__"
private const val MASK_LENGTH: Int = 10
private const val PLACEHOLDER: String = "+7 (___) ___-__-__"

@Composable
fun PhoneTextField(
    text: String,
    captionFieldModifier: Modifier = Modifier,
    textFieldModifier: Modifier = Modifier,
    isError: Boolean = false,
    errorMessage: String? = null,
    onTextFieldStateChanged: (state: TextFieldState, type: TextFieldType) -> Unit = { _, _ -> },
    onTextChanged: (text: String, isFilled: Boolean) -> Unit
) {
    ElytsTextField(
        text = text,
        hint = stringResource(resource = Res.string.phone_hint),
        placeHolder = PLACEHOLDER,
        captionModifier = captionFieldModifier,
        textFieldModifier = textFieldModifier.height(48.dp),
        isError = isError,
        errorMessage = errorMessage,
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Phone
        ),
        caption = {
            Text(
                text = errorMessage.orEmpty(),
                modifier = Modifier.padding(top = 8.dp),
                style = AppTheme.typography.text_12.copy(it.textColor)
            )
        },
        visualTransformation = MaskVisualTransformation(MASK),
        onTextFieldStateChanged = { onTextFieldStateChanged(it, TextFieldType.Phone) },
        onTextChanged = { phone ->
            val isFilled = phone.length == MASK_LENGTH
            if (phone.length <= MASK_LENGTH) {
                onTextChanged(phone.filter { it.isDigit() }, isFilled)
            }
        }
    )
}

class MaskVisualTransformation(private val mask: String) : VisualTransformation {
    private val specialSymbolsIndices = mask.indices.filter { mask[it] != '_' }

    override fun filter(text: AnnotatedString): TransformedText {
        var out = ""
        var maskIndex = 0
        text.forEach { char ->
            while (specialSymbolsIndices.contains(maskIndex)) {
                out += mask[maskIndex]
                maskIndex++
            }
            out += char
            maskIndex++
        }
        return TransformedText(AnnotatedString(out), offsetTranslator())
    }

    private fun offsetTranslator() = object : OffsetMapping {
        override fun originalToTransformed(offset: Int): Int {
            var noneDigitCount = 0
            var i = 0
            while (i < offset + noneDigitCount) {
                if (mask[i++] != '_') noneDigitCount++
            }
            return offset + noneDigitCount
        }

        override fun transformedToOriginal(offset: Int): Int {
            return offset - mask.take(offset).count { it != '_' }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    val phoneField = remember {
        mutableStateOf("")
    }

    Column {
        PhoneTextField(text = phoneField.value) { phone, _ ->
            phoneField.value = phone
        }

        Text(text = phoneField.value)
        Text(text = phoneField.value.length.toString())
    }
}