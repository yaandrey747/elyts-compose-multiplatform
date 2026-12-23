package components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import components.extensions.rippleClickable
import elyts.core.common.generated.resources.ic_copy
import elyts.feature.product.presentation.generated.resources.Res
import elyts.feature.product.presentation.generated.resources.product_code
import components.components.HSpacer
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import shared.AppTheme
import shared.clipboard.PutBufferText
import elyts.core.common.generated.resources.Res as ResCommon

@Composable
internal fun ProductInformationView(
    modifier: Modifier,
    brandName: String,
    model: String,
    code: String,
    codeCopyClick: () -> Unit,
) {
    val isCopy = remember { mutableStateOf(false) }

    if (isCopy.value) {
        PutBufferText(
            label = buildString {
                append(brandName)
                append("\n")
                append(model)
                append("Код товара:")
                append(code)
            },
            text = code
        )

        isCopy.value = false
    }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = brandName,
            color = AppTheme.colors.neutral500,
            style = AppTheme.typography.h5
        )

        Text(
            text = model,
            color = AppTheme.colors.neutral500,
            style = AppTheme.typography.text_12
        )

        Row(
            modifier = Modifier.rippleClickable {
                isCopy.value = true
                codeCopyClick()
            },
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = stringResource(Res.string.product_code, code, code),
                color = AppTheme.colors.neutral200,
                style = AppTheme.typography.text_12
            )

            HSpacer(2)

            Icon(
                painter = painterResource(ResCommon.drawable.ic_copy),
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = AppTheme.colors.neutral200
            )
        }
    }
}