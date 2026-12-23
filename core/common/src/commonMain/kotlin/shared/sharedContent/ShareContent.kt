package shared.sharedContent

import androidx.compose.runtime.Composable

@Composable
expect fun ShareLink(
    title: String,
    subtitle: String?,
    imageUrl: String?,
    url: String,
)