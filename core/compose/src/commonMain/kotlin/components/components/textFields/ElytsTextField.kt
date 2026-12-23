package components.components.textFields

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import components.components.HSpacer
import components.components.preview.PreviewColumn
import components.extensions.modifyIf
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

val TextFieldState.isFocused
    get() = TextFieldState.Focused == this

val TextFieldState.isError
    get() = TextFieldState.Error == this

@Composable
fun ElytsTextField(
    text: String,
    captionModifier: Modifier = Modifier,
    textFieldModifier: Modifier = Modifier,
    hint: String,
    placeHolder: String? = null,
    isError: Boolean = false,
    errorMessage: String? = null,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    singleLine: Boolean = true,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    startIcon: (@Composable RowScope.() -> Unit)? = null,
    endIcon: (@Composable RowScope.() -> Unit)? = null,
    caption: (@Composable ColumnScope.(state: TextFieldState) -> Unit)? = null,
    isVisibleCaptionAdditional: Boolean? = null,
    contentAlignment: Alignment = Alignment.CenterStart,
    onTextFieldStateChanged: (TextFieldState) -> Unit = {},
    onTextChanged: (text: String) -> Unit
) {
    var fieldState by remember { mutableStateOf<TextFieldState>(TextFieldState.Unfocused) }
    var isVisibleCaption by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(errorMessage) {
        fieldState = if (errorMessage.isNullOrBlank()) {
            TextFieldState.Unfocused
        } else {
            TextFieldState.Error
        }
        isVisibleCaption = fieldState == TextFieldState.Error
    }

    LaunchedEffect(isError) {
        fieldState = if (isError) {
            TextFieldState.Error
        } else {
            TextFieldState.Unfocused
        }
    }

    Column(
        modifier = captionModifier
            .animateContentSize()
            .modifyIf(isVisibleCaptionAdditional == true) {
                then(
                    Modifier
                        .heightIn(70.dp)
                )
            }
            .modifyIf(
                !isVisibleCaption &&
                        !fieldState.isFocused &&
                        isVisibleCaptionAdditional == false
            ) {
                then(
                    Modifier
                        .height(48.dp)
                )
            }
    ) {
        BasicTextField(
            value = text,
            modifier = textFieldModifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .background(color = AppTheme.colors.white)
                .onFocusChanged {
                    fieldState = when {
                        it.isFocused && !fieldState.isFocused -> TextFieldState.Focused
                        !it.isFocused && fieldState.isFocused -> TextFieldState.Unfocused
                        else -> TextFieldState.Unfocused
                    }

                    onTextFieldStateChanged(fieldState)
                }
                .animateContentSize(),
            textStyle = when (fieldState) {
                TextFieldState.Error -> AppTheme.typography.text_14.copy(
                    color = fieldState.textColor
                )

                TextFieldState.Focused -> AppTheme.typography.text_14.copy(
                    color = fieldState.textColor
                )

                TextFieldState.Unfocused -> AppTheme.typography.text_14.copy(
                    color = fieldState.textColor
                )
            },
            keyboardActions = keyboardActions,
            keyboardOptions = keyboardOptions,
            singleLine = singleLine,
            visualTransformation = visualTransformation,
            cursorBrush = SolidColor(AppTheme.colors.neutral300),
            onValueChange = { onTextChanged(it.trimEnd()) }
        ) { field ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .border(
                        width = 1.dp,
                        color = fieldState.borderColor
                    )
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                startIcon?.let {
                    it.invoke(this)

                    HSpacer(8)
                }

                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .weight(1f),
                    contentAlignment = contentAlignment
                ) {
                    field()

                    if (fieldState.isFocused && text.isBlank() && !placeHolder.isNullOrBlank()) {
                        Text(
                            text = placeHolder,
                            modifier = Modifier.wrapContentSize(),
                            style = AppTheme.typography.text_14.copy(color = AppTheme.colors.neutral300)
                        )
                    }

                    if (text.isBlank() && !fieldState.isFocused) {
                        Text(
                            text = hint,
                            modifier = Modifier.wrapContentSize(),
                            style = AppTheme.typography.text_14.copy(color = fieldState.textColor)
                        )
                    }
                }

                endIcon?.let {
                    HSpacer(8)
                    it.invoke(this)
                }
            }
        }

        caption?.let {
            AnimatedVisibility(
                visible = isVisibleCaption || isVisibleCaptionAdditional == true,
                enter = slideInVertically() + fadeIn(),
                exit = slideOutVertically() + fadeOut()
            ) {
                this@Column.caption(fieldState)
            }
        }
    }
}

@Preview
@Composable
private fun Preview() {
    val mutableText = remember {
        mutableStateOf("")
    }

    PreviewColumn {
        ElytsTextField(
            text = mutableText.value,
            hint = "Имя",
            captionModifier = Modifier.wrapContentHeight(),
        ) {
            mutableText.value = it
        }

        ElytsTextField(
            text = mutableText.value,
            hint = "Имя",
            captionModifier = Modifier.wrapContentHeight(),
        ) {
            mutableText.value = it
        }
    }
}

sealed class TextFieldState(
    val borderColor: Color,
    val textColor: Color
) {
    data object Unfocused : TextFieldState(
        borderColor = Color(0xffC8CCD1),
        textColor = Color(0xff041D30),
    )

    data object Focused : TextFieldState(
        borderColor = Color(0xff626D7B),
        textColor = Color(0xff041D30),
    )

    data object Error : TextFieldState(
        borderColor = Color(0xFFA31111),
        textColor = Color(0xFFA31111),
    )
}