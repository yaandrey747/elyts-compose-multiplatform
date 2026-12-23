package shared.sharedContent

import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.core.net.toUri

@Composable
actual fun ShareLink(
    title: String,
    subtitle: String?,
    imageUrl: String?,
    url: String,
) {
    val context = LocalContext.current

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TITLE, title)
        putExtra(Intent.EXTRA_SUBJECT, subtitle)
        putExtra(Intent.EXTRA_TEXT, url)
        if (!imageUrl.isNullOrBlank()) {
            putExtra(Intent.EXTRA_SUBJECT, imageUrl.toUri())
        }
    }
    context.startActivity(Intent.createChooser(intent, null))
}