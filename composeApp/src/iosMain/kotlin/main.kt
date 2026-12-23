import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.window.ComposeUIViewController
import components.shared.LocalNativeViewFactory
import components.shared.NativeViewFactory
import elyts.ru.ElytsApp
import elyts.ru.di.appModule
import org.koin.core.context.startKoin
import platform.UIKit.UIViewController
import shared.LocalNativeHelpersFactory
import shared.NativeHelpersFactory

fun MainViewController(nativeViewFactory: MainNativeViewFactory): UIViewController = ComposeUIViewController {
    CompositionLocalProvider(
        LocalNativeViewFactory provides nativeViewFactory,
        LocalNativeHelpersFactory provides nativeViewFactory,
    ) {
        ElytsApp(true)
    }
}

interface MainNativeViewFactory: NativeViewFactory, NativeHelpersFactory

fun initKoin() {
    val koinApp = startKoin {
        modules(appModule)
    }.koin
}
