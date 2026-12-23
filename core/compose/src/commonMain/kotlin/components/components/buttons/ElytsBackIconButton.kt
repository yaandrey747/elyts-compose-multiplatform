package components.components.buttons

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import shared.AppTheme

@Composable
fun ElytsBackIconButton(
    onBackPressed: () -> Unit
) {
    IconButton(
        onClick = onBackPressed,
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
            modifier = Modifier.size(14.dp),
            contentDescription = null,
            tint = AppTheme.colors.neutral500
        )
    }
}