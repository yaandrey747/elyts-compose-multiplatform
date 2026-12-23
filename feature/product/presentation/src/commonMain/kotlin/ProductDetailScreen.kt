import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.composegears.tiamat.NavBackHandler
import com.composegears.tiamat.NavDestinationScope
import com.composegears.tiamat.koin.koinTiamatViewModel
import com.composegears.tiamat.navArgs
import com.composegears.tiamat.navController
import components.components.LoadingView
import components.components.ScreenContainer
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import models.ProductScreenAction
import models.ProductScreenEvent
import models.ProductScreenState
import shared.AppTheme
import shared.LocalBottomNavVisibility


@Composable
fun NavDestinationScope<NavConst.Arguments.ProductDetailScreenArgs>.ProductDetailScreen(screens: Screens) {
    val viewModel = koinTiamatViewModel<ProductDetailViewModel>()
    val state by viewModel.viewStates().collectAsStateWithLifecycle()
    val args = navArgs()
    val navController = navController()
    val scrollState = rememberLazyListState()
    val localVisibilityBottomNav = LocalBottomNavVisibility.current

    NavBackHandler(true) {
        navController.back()
    }

    LaunchedEffect(Unit) {
        viewModel.obtainEvent(
            ProductScreenEvent.LoadScreen(
                productId = args.productId,
                sectionId = args.sectionId,
                recommendationBlockName = args.recommendationBlock
            )
        )
    }

    LaunchedEffect(Unit) {
        viewModel.viewActions().collectLatest { action ->
            when (action) {
                is ProductScreenAction.HandleLink -> TODO()
                ProductScreenAction.NavigateToBasket -> TODO()
                ProductScreenAction.OnBack -> navController.back()
                is ProductScreenAction.OpenWebView -> TODO()
                ProductScreenAction.ScrollToImageOnModel -> TODO()
                is ProductScreenAction.ShowFullImageViewer -> {
                    localVisibilityBottomNav.value = false
                    navController.parent?.navigate(
                        screens.imageViewerFullScreenDest,
                        NavConst.Arguments.ImageViewerFullScreenArgs(
                            currentPosition = action.currentPosition,
                            images = action.images
                        )
                    )
                }

                null -> TODO()
            }
        }
    }

    ScreenContainer {
        AnimatedContent(
            targetState = state.state,
            modifier = Modifier.fillMaxSize().background(color = AppTheme.colors.neutral).systemBarsPadding()
        ) { targetState ->
            when (targetState) {
                ProductScreenState.State.Default -> {
                    ProductScreenContent(
                        state = state,
                        scrollState = scrollState,
                        eventHandler = viewModel::obtainEvent
                    )
                }

                ProductScreenState.State.Loading -> {
                    LoadingView(modifier = Modifier.fillMaxSize())
                }

                is ProductScreenState.State.Error -> {

                }
            }
        }
    }
}