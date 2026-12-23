package components.shared.horizontalPager

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
actual fun ElytsHorizontalPager(
    pageCount: Int,
    modifier: Modifier,
    initialPage: Int,
    pageSize: Dp,
    content: @Composable (page: Int) -> Unit
) {
    Button(onClick = {}) {
        Text("ClickMe")
    }
}