package components.components.textFields

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.brand_screen_search_hint
import elyts.core.common.generated.resources.ic_close
import elyts.core.common.generated.resources.ic_search
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
fun SearchTextField(
    text: String,
    hint: String,
    modifier: Modifier = Modifier,
    onTextChanged: (String) -> Unit,
) {
    val focus = LocalFocusManager.current

    ElytsTextField(
        text = text,
        textFieldModifier = modifier
            .fillMaxWidth()
            .height(48.dp),
        hint = hint,
        startIcon = {
            Icon(
                painter = painterResource(Res.drawable.ic_search),
                contentDescription = null,
                tint = AppTheme.colors.neutral500
            )
        },
        endIcon = {
            if (text.isNotBlank()) {
                IconButton(onClick = {
                    onTextChanged("")
                    focus.clearFocus()
                }) {
                    Icon(
                        painter = painterResource(Res.drawable.ic_close),
                        contentDescription = null,
                        tint = AppTheme.colors.neutral300
                    )
                }
            }
        },
        onTextChanged = onTextChanged
    )
}

@Preview
@Composable
private fun Preview() {
    SearchTextField(
        text = "",
        hint = stringResource(Res.string.brand_screen_search_hint),
        modifier = Modifier.fillMaxWidth()
    ) { }
}