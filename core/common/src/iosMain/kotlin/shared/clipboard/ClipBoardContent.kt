package shared.clipboard

import androidx.compose.runtime.Composable
import platform.UIKit.UIPasteboard

@Composable
actual fun PutBufferText(label: String?, text: String) {
    UIPasteboard.generalPasteboard.setString(text)
}