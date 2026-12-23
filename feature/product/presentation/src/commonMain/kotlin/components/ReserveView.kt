package components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import elyts.feature.product.presentation.generated.resources.Res
import elyts.feature.product.presentation.generated.resources.product_screen_in_reserve
import elyts.feature.product.presentation.generated.resources.product_screen_in_reserve_description
import components.components.VSpacer
import org.jetbrains.compose.resources.stringResource
import shared.AppTheme

@Composable
internal fun ReserveView(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .background(color = AppTheme.colors.neutral20)
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(Res.string.product_screen_in_reserve),
            style = AppTheme.typography.h6.copy(color = AppTheme.colors.neutral500)
        )

        VSpacer(height = 4)

        Text(
            text = stringResource(Res.string.product_screen_in_reserve_description),
            style = AppTheme.typography.text_12.copy(color = AppTheme.colors.neutral500),
        )
    }
}