import com.composegears.tiamat.NavDestination

interface Screens {
    val splashScreenDest: NavDestination<Unit>
    val welcomeScreenDest: NavDestination<Unit>
    val onBoardingScreenDest: NavDestination<Unit>
    val mainScreenDest: NavDestination<Unit>
    val homeScreenDest: NavDestination<Unit>
    val catalogScreenDest: NavDestination<Unit>
    val brandsScreenDest: NavDestination<Unit>
    val basketScreenDest: NavDestination<Unit>
    val profileScreenDest: NavDestination<Unit>
    val productDetailScreenDest: NavDestination<NavConst.Arguments.ProductDetailScreenArgs>
    val tableSizesScreenDest: NavDestination<Unit>
    val imageViewerFullScreenDest: NavDestination<NavConst.Arguments.ImageViewerFullScreenArgs>

    val screensFlow: ScreensFlow
}

interface ScreensFlow {
    val mainFlow: NavDestination<Unit>
    val catalogFlow: NavDestination<Unit>
    val brandsFlow: NavDestination<Unit>
    val basketFlow: NavDestination<Unit>
    val profileFlow: NavDestination<Unit>
}