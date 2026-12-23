package shared.clipboard

import android.content.ClipData
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.ClipEntry
import androidx.compose.ui.platform.LocalClipboardManager

@Composable
actual fun PutBufferText(label: String?, text: String) {
    val clipboardManager = LocalClipboardManager.current
    clipboardManager.setClip(
        clipEntry = ClipEntry(
            clipData = ClipData.newPlainText(
                label,
                text
            )
        )
    )
}