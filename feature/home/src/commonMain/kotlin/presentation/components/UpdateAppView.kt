package presentation.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.main_fragment_update_app
import elyts.core.common.generated.resources.update
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import shared.AppTheme

@Composable
fun UpdateAppView(
    modifier: Modifier = Modifier,
    onClose: () -> Unit,
    onUpdate: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .border(1.dp, color = AppTheme.colors.neutral500, shape = RectangleShape)
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .padding(top = 40.dp, bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
        ) {
            Text(
                text = stringResource(resource = Res.string.main_fragment_update_app).uppercase(),
                textAlign = TextAlign.Center,
                style = AppTheme.typography.text_14
            )

            Button(
                onClick = onUpdate,
                colors = ButtonDefaults.buttonColors(
                    containerColor = AppTheme.colors.neutral500,
                    contentColor = AppTheme.colors.white
                ),
                shape = RectangleShape
            ) {
                Text(
                    text = stringResource(resource = Res.string.update)
                )
            }
        }

        IconButton(
            onClick = onClose,
            modifier = Modifier.align(Alignment.TopEnd)
        ) {
            Icon(imageVector = Icons.Rounded.Close, contentDescription = null)
        }
    }
}

@Preview
@Composable
private fun Preview() {
    UpdateAppView(onClose = {}) {

    }
}