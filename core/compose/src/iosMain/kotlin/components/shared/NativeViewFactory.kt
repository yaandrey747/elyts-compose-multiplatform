package components.shared

import androidx.compose.runtime.staticCompositionLocalOf
import platform.UIKit.UIViewController


val LocalNativeViewFactory = staticCompositionLocalOf<NativeViewFactory> {
    error("LocalNativeViewFactory not provided")
}

interface NativeViewFactory {
    fun createButton(text: String): UIViewController
}