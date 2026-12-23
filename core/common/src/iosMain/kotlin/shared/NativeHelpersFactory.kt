package shared

import androidx.compose.runtime.staticCompositionLocalOf


val LocalNativeHelpersFactory = staticCompositionLocalOf<NativeHelpersFactory> {
    error("LocalNativeViewFactory not provided")
}

interface NativeHelpersFactory {
    fun startLocation(onLocationListener: (String?) -> Unit)
}