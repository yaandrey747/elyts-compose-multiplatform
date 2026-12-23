package components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import elyts.feature.product.presentation.generated.resources.Res
import elyts.feature.product.presentation.generated.resources.additional_info_description_link
import elyts.feature.product.presentation.generated.resources.additional_info_description_text
import elyts.feature.product.presentation.generated.resources.additional_info_title
import components.components.VSpacer
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
internal fun FountInCheaperInfoView(
    modifier: Modifier = Modifier,
    onClickLink: () -> Unit
) {
    Column(
        modifier = modifier
            .background(color = AppTheme.colors.neutral20)
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(Res.string.additional_info_title),
            style = AppTheme.typography.h6.copy(color = AppTheme.colors.neutral500)
        )

        VSpacer(height = 4)

        Text(
            text = buildAnnotatedString {
                append(stringResource(Res.string.additional_info_description_text))
                append(" ")

                withLink(
                    link = LinkAnnotation.Url(
                        url = stringResource(Res.string.additional_info_description_link),
                        styles = withStyle(
                            style = SpanStyle(
                                textDecoration = TextDecoration.Underline
                            ),
                            block = { TextLinkStyles() }
                        ),
                        linkInteractionListener = {
                            onClickLink()
                        }
                    ),
                ) {
                    withStyle(
                        style = SpanStyle(textDecoration = TextDecoration.Underline),
                    ) {
                        append(stringResource(Res.string.additional_info_description_link))
                    }
                }
            },
            style = AppTheme.typography.text_12.copy(color = AppTheme.colors.neutral500),
        )
    }
}

@Preview
@Composable
private fun Preview() {
    FountInCheaperInfoView {

    }
}