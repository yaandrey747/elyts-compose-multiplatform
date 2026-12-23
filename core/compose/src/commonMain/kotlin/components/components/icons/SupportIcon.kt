package components.components.icons

import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.ic_fab_message_black
import org.jetbrains.compose.resources.painterResource
import shared.AppTheme

@Composable
fun SupportIcon(onClick: () -> Unit = {}) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .shadow(elevation = 10.dp, shape = CircleShape)
            .clip(CircleShape)
            .background(color = AppTheme.colors.white)
    ) {
        Icon(
            painter = painterResource(Res.drawable.ic_fab_message_black),
            contentDescription = null,
        )
    }
}