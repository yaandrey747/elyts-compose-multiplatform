package shared.clipboard

import androidx.compose.runtime.Composable

@Composable
expect fun PutBufferText(label: String?, text: String)