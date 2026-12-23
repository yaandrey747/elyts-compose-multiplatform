package elyts.ru.presentation

import NavConst
import ProductDetailScreen
import Screens
import ScreensFlow
import SplashScreen
import WelcomeScreen
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.composegears.tiamat.NavDestination
import com.composegears.tiamat.Navigation
import com.composegears.tiamat.StorageMode
import com.composegears.tiamat.navArgs
import com.composegears.tiamat.navController
import com.composegears.tiamat.navigationPlatformDefault
import com.composegears.tiamat.rememberNavController
import components.PredictiveBackContainer
import components.components.imageViwer.ImageViewerFullScreenContent
import elyts.ru.BrandsScreen
import elyts.ru.OnBoardingScreen
import presentation.HomeScreen

object AppScreens : Screens {
    override val splashScreenDest = NavDestination(NavConst.Route.SPLASH) {
        SplashScreen(this@AppScreens)
    }

    override val welcomeScreenDest = NavDestination(NavConst.Route.WELCOME) {
        WelcomeScreen(this@AppScreens)
    }

    override val onBoardingScreenDest = NavDestination(NavConst.Route.ONBOARDING) {
        OnBoardingScreen(this@AppScreens)
    }

    override val mainScreenDest = NavDestination<Unit>(NavConst.Route.MAIN) {

    }

    override val homeScreenDest = NavDestination(NavConst.Route.HOME) {
        HomeScreen(this@AppScreens)
    }

    override val catalogScreenDest = NavDestination<Unit>(NavConst.Route.CATALOG) {

    }

    override val brandsScreenDest = NavDestination(NavConst.Route.BRANDS) {
        BrandsScreen(this@AppScreens)
    }

    override val basketScreenDest = NavDestination<Unit>(NavConst.Route.BASKET) {

    }

    override val profileScreenDest = NavDestination<Unit>(NavConst.Route.PROFILE) {

    }

    override val productDetailScreenDest = NavDestination(NavConst.Route.PRODUCT) {
        ProductDetailScreen(screens = this@AppScreens)
    }

    override val tableSizesScreenDest = NavDestination<Unit>(NavConst.Route.TABLE_SIZES) {

    }
    override val imageViewerFullScreenDest =
        NavDestination<NavConst.Arguments.ImageViewerFullScreenArgs>(
            NavConst.Route.IMAGE_VIEWER_SCREEN
        ) {
            val navController = navController()
            val args = navArgs()

            ImageViewerFullScreenContent(
                currentPosition = args.currentPosition,
                images = args.images,
                onCloseClick = {
                    navController.back()
                }
            )
        }
    override val screensFlow: ScreensFlow = object : ScreensFlow {
        override val mainFlow = NavDestination<Unit>(NavConst.RouteFlow.HOME_FLOW) {
            val navController = rememberNavController(
                key = NavConst.RouteFlow.HOME_FLOW,
                storageMode = StorageMode.Memory,
                startDestination = homeScreenDest,
                destinations = arrayOf(
                    homeScreenDest,
                    productDetailScreenDest,
                ),
            )

            PredictiveBackContainer(
                navController = navController,
                enabled = true,
                modifier = Modifier.fillMaxSize()
            ) {
                Navigation(
                    navController = navController,
                    modifier = Modifier.fillMaxSize(),
                ) { navigationPlatformDefault(it) }
            }
        }

        override val catalogFlow = NavDestination<Unit>(NavConst.RouteFlow.CATALOG_FLOW) {
            val navController = rememberNavController(
                key = NavConst.RouteFlow.CATALOG_FLOW,
                storageMode = StorageMode.Memory,
                startDestination = catalogScreenDest,
                destinations = arrayOf(
                    catalogScreenDest
                ),
            )

            PredictiveBackContainer(
                navController = navController,
                enabled = true,
                modifier = Modifier.fillMaxSize()
            ) {
                Navigation(navController) { navigationPlatformDefault(it) }
            }
        }

        override val brandsFlow = NavDestination<Unit>(NavConst.RouteFlow.BRANDS_FLOW) {
            val navController = rememberNavController(
                key = NavConst.RouteFlow.BRANDS_FLOW,
                storageMode = StorageMode.Memory,
                startDestination = brandsScreenDest,
                destinations = arrayOf(
                    brandsScreenDest
                ),
            )

            PredictiveBackContainer(
                navController = navController,
                enabled = true,
                modifier = Modifier.fillMaxSize()
            ) {
                Navigation(navController) { navigationPlatformDefault(it) }
            }
        }

        override val basketFlow = NavDestination<Unit>(NavConst.RouteFlow.BASKET_FLOW) {
            val navController = rememberNavController(
                key = NavConst.RouteFlow.BASKET_FLOW,
                storageMode = StorageMode.Memory,
                startDestination = basketScreenDest,
                destinations = arrayOf(
                    basketScreenDest
                ),
            )

            PredictiveBackContainer(
                navController = navController,
                enabled = true,
                modifier = Modifier.fillMaxSize()
            ) {
                Navigation(navController) { navigationPlatformDefault(it) }
            }
        }

        override val profileFlow = NavDestination<Unit>(NavConst.RouteFlow.PROFILE_FLOW) {
            val navController = rememberNavController(
                key = NavConst.RouteFlow.PROFILE_FLOW,
                storageMode = StorageMode.Memory,
                startDestination = profileScreenDest,
                destinations = arrayOf(
                    profileScreenDest
                ),
            )

            PredictiveBackContainer(
                navController = navController,
                enabled = true,
                modifier = Modifier.fillMaxSize()
            ) {
                Navigation(navController) { navigationPlatformDefault(it) }
            }
        }
    }
}