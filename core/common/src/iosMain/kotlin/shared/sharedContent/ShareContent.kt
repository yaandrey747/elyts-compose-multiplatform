package shared.sharedContent

import androidx.compose.runtime.Composable
import platform.UIKit.UIActivityViewController
import platform.UIKit.UIApplication

@Composable
actual fun ShareLink(
    title: String,
    subtitle: String?,
    imageUrl: String?,
    url: String,
) {
    val viewController = UIActivityViewController(listOf(url), null)
    UIApplication.sharedApplication.keyWindow?.rootViewController?.presentViewController(
        viewController,
        true,
        null
    )
}