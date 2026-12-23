package components.shared.horizontalPager

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.UIKitView
import androidx.compose.ui.viewinterop.UIKitViewController
import components.shared.LocalNativeViewFactory
import kotlinx.cinterop.ExperimentalForeignApi

@Composable
actual fun ElytsHorizontalPager(
    pageCount: Int,
    modifier: Modifier,
    initialPage: Int,
    pageSize: Dp,
    content: @Composable (page: Int) -> Unit
) {
    val factory = LocalNativeViewFactory.current

    UIKitViewController(
        factory = {
            factory.createButton("123")
        },
        Modifier.fillMaxWidth().heightIn(450.dp)
    )
}
