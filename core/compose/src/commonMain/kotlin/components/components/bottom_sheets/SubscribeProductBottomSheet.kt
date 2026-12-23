package components.components.bottom_sheets

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import components.extensions.clearFocusFromTap
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.send
import elyts.core.common.generated.resources.subscribe_product_bs_agreement_first
import elyts.core.common.generated.resources.subscribe_product_bs_agreement_second
import elyts.core.common.generated.resources.subscribe_product_bs_description
import elyts.core.common.generated.resources.subscribe_product_bs_title
import components.components.VSpacer
import components.components.buttons.ElytsFilledButton
import components.components.textFields.EmailTextField
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubscribeProductBottomSheet(
    email: String,
    sheetState: SheetState,
    onDismiss: () -> Unit,
    onClickPrivacyPolicy: () -> Unit,
    onEmailChanged: (String) -> Unit,
    onClickSend: (String) -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        modifier = Modifier.clearFocusFromTap(),
        sheetState = sheetState,
        shape = RectangleShape,
        containerColor = AppTheme.colors.white,
        contentWindowInsets = { WindowInsets(16.dp, 0.dp, 16.dp, 50.dp) }
    ) {
        Text(
            text = stringResource(Res.string.subscribe_product_bs_title),
            style = AppTheme.typography.h6,
            color = AppTheme.colors.neutral500,
        )

        VSpacer(12)

        Text(
            text = stringResource(Res.string.subscribe_product_bs_description),
            style = AppTheme.typography.text_14,
            color = AppTheme.colors.neutral500,
        )

        VSpacer(12)

        EmailTextField(text = email) {
            onEmailChanged(it)
        }

        VSpacer(6)

        PrivacyPolicyText(onClickPrivacyPolicy)

        VSpacer(20)

        ElytsFilledButton(
            text = stringResource(Res.string.send),
            modifier = Modifier.fillMaxWidth(),
            enabled = email.isNotBlank()
        ) {
            onClickSend(email)
        }
    }
}

@Composable
private fun PrivacyPolicyText(
    onClick: () -> Unit,
) {
    Text(
        text = buildAnnotatedString {
            append(stringResource(Res.string.subscribe_product_bs_agreement_first))

            withLink(
                LinkAnnotation.Url(
                    url = "",
                    styles = TextLinkStyles(
                        style = SpanStyle(textDecoration = TextDecoration.Underline)
                    ),
                    linkInteractionListener = { onClick() }
                )) {
                append(stringResource(Res.string.subscribe_product_bs_agreement_second))
            }
        },
        style = AppTheme.typography.text_12,
        color = AppTheme.colors.neutral300
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
private fun BasketNotAvailablePreview() {
    SubscribeProductBottomSheet(
        sheetState = rememberModalBottomSheetState(),
        email = "",
        onDismiss = {},
        onClickPrivacyPolicy = {},
        onEmailChanged = {},
        onClickSend = {}
    )
}