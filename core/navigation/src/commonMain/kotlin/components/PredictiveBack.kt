package components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.composegears.tiamat.NavController

@Composable
expect fun PredictiveBackContainer(
    navController: NavController,
    enabled: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
)