package components.components.textFields

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.default_hint_enter_text
import org.jetbrains.compose.resources.stringResource

@Composable
fun CommentsTextField(
    text: String,
    modifier: Modifier,
    onTextChanged: (String) -> Unit
) {
    ElytsTextField(
        text = text,
        textFieldModifier = modifier,
        hint = stringResource(resource = Res.string.default_hint_enter_text),
        singleLine = false,
        contentAlignment = Alignment.TopStart,
        onTextChanged = onTextChanged
    )
}