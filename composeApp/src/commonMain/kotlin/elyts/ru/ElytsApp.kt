package elyts.ru

import NavConst
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.IntSize
import coil3.ImageLoader
import coil3.compose.setSingletonImageLoaderFactory
import coil3.disk.DiskCache
import coil3.memory.MemoryCache
import coil3.request.CachePolicy
import coil3.request.crossfade
import com.composegears.tiamat.NavController
import com.composegears.tiamat.Navigation
import com.composegears.tiamat.StorageMode
import com.composegears.tiamat.navigationFadeInOut
import com.composegears.tiamat.rememberNavController
import elyts.ru.presentation.AppScreens
import elyts.ru.presentation.MainContent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import okio.FileSystem
import shared.AppTheme
import shared.Device
import shared.LocalBottomNavVisibility
import shared.LocalDeviceProvider
import shared.LocalPlatformIsIos
import shared.LocalScreenSize
import shared.SystemAppearance

@Composable
internal fun ElytsApp(
    isIos: Boolean,
    navControllerConfig: NavController.() -> Unit = {},
    overlay: @Composable (navController: NavController) -> Unit = {},
) {
    val mutableScreenSize = remember { mutableStateOf(IntSize.Zero) }
    val bottomVisibilityState = remember { mutableStateOf(false) }
    AppTheme.initDefaultFont()

    SystemAppearance(true)

    setSingletonImageLoaderFactory {
        ImageLoader.Builder(it)
            .crossfade(true)
            .memoryCachePolicy(CachePolicy.ENABLED)
            .memoryCache {
                MemoryCache.Builder().maxSizePercent(it, 0.2).strongReferencesEnabled(true).build()
            }
            .diskCache {
                DiskCache.Builder().directory(FileSystem.SYSTEM_TEMPORARY_DIRECTORY / "image_cache")
                    .maxSizeBytes(128L * 1024 * 1024)
                    .build()
            }
            .coroutineContext(Dispatchers.IO)
            .build()
    }

    CompositionLocalProvider(
        LocalScreenSize provides mutableScreenSize,
        LocalBottomNavVisibility provides bottomVisibilityState,
        LocalPlatformIsIos provides isIos,
        LocalDeviceProvider provides Device.Phone
    ) {
        Layout(
            content = {
                val rootNavController = rememberNavController(
                    key = NavConst.Route.ROOT,
                    storageMode = StorageMode.Memory,
                    startDestination = AppScreens.splashScreenDest,
                    destinations = arrayOf(
                        AppScreens.splashScreenDest,
                        AppScreens.welcomeScreenDest,
                        AppScreens.onBoardingScreenDest,
                        AppScreens.screensFlow.mainFlow,
                        AppScreens.screensFlow.brandsFlow,
                        AppScreens.screensFlow.catalogFlow,
                        AppScreens.screensFlow.basketFlow,
                        AppScreens.screensFlow.profileFlow,
                        AppScreens.imageViewerFullScreenDest,
                    ),
                    configuration = navControllerConfig
                )

                MainContent(
                    rootNavController
                ) {
                    Navigation(
                        navController = rootNavController,
                        modifier = Modifier
                            .fillMaxSize(),
                    ) { navigationFadeInOut() }

                    overlay(rootNavController)
                }
            },
            modifier = Modifier.fillMaxSize(),
            measurePolicy = { measurables, constraints ->
                val width = constraints.maxWidth
                val height = constraints.maxHeight

                mutableScreenSize.value = IntSize(width, height)

                val placeables = measurables.map { measurable ->
                    measurable.measure(constraints)
                }

                layout(width, height) {
                    var yPosition = 0
                    placeables.forEach { placeable ->
                        placeable.placeRelative(x = 0, y = yPosition)
                        yPosition += placeable.height
                    }
                }
            }
        )
    }
}
