package components.bottomSheet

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
import androidx.compose.ui.unit.dp
import components.SplitInfoView
import components.components.buttons.ElytsFilledButton
import elyts.feature.product.presentation.generated.resources.Res
import elyts.feature.product.presentation.generated.resources.its_clear
import elyts.feature.product.presentation.generated.resources.product_screen_split_description
import elyts.feature.product.presentation.generated.resources.product_screen_split_title
import components.components.VSpacer
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SplitModalBottomSheet(
    sheetState: SheetState,
    onDismissRequest: () -> Unit,
) {
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        shape = RectangleShape,
        containerColor = AppTheme.colors.white,
        contentWindowInsets = { WindowInsets(16.dp, 0.dp, 16.dp, 0.dp) }
    ) {
        Text(
            text = stringResource(Res.string.product_screen_split_title),
            style = AppTheme.typography.h6,
        )

        VSpacer(12)

        Text(
            text = stringResource(Res.string.product_screen_split_description),
            style = AppTheme.typography.text_14,
        )

        VSpacer(28)

        SplitInfoView(modifier = Modifier)

        VSpacer(28)

        ElytsFilledButton(
            text = stringResource(Res.string.its_clear),
            modifier = Modifier.fillMaxWidth()
        ) {
            onDismissRequest()
        }

        VSpacer(42)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview
@Composable
private fun Preview() {
    SplitModalBottomSheet(rememberModalBottomSheetState()) { }
}