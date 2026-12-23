package elyts.ru.presentation

import NavConst
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.composegears.tiamat.NavController
import components.BottomNavItemType
import components.BottomNavigationView
import components.bottomItemsList
import shared.AppTheme

@Composable
fun MainContent(navController: NavController, content: @Composable (PaddingValues) -> Unit) {
    var bottomNavItems by rememberSaveable {
        mutableStateOf(bottomItemsList)
    }

    val currentBottomNavItem = bottomNavItems.firstOrNull { it.selected }

    LaunchedEffect(navController.current?.name) {
        val bottomItemType = when (navController.current?.name) {
            NavConst.RouteFlow.HOME_FLOW -> BottomNavItemType.Main
            NavConst.RouteFlow.BRANDS_FLOW -> BottomNavItemType.Brands
            NavConst.RouteFlow.CATALOG_FLOW -> BottomNavItemType.Catalog
            NavConst.RouteFlow.BASKET_FLOW -> BottomNavItemType.Basket
            NavConst.RouteFlow.PROFILE_FLOW -> BottomNavItemType.Profile
            else -> null
        }

        if (currentBottomNavItem?.type == bottomItemType) return@LaunchedEffect
        bottomItemType?.let { type ->
            bottomNavItems = bottomNavItems.map {
                it.copy(selected = it.type == type)
            }
        }
    }


    LaunchedEffect(currentBottomNavItem?.type) {
        when (currentBottomNavItem?.type) {
            BottomNavItemType.Main -> navController.popToTop(AppScreens.screensFlow.mainFlow)
            BottomNavItemType.Catalog -> navController.popToTop(AppScreens.screensFlow.catalogFlow)
            BottomNavItemType.Brands -> navController.popToTop(AppScreens.screensFlow.brandsFlow)
            BottomNavItemType.Basket -> navController.popToTop(AppScreens.screensFlow.basketFlow)
            BottomNavItemType.Profile -> navController.popToTop(AppScreens.screensFlow.profileFlow)
            else -> Unit
        }
    }

    Scaffold(
        bottomBar = {
            BottomNavigationView(
                items = bottomNavItems
            ) { type ->
                bottomNavItems = bottomNavItems.map {
                    it.copy(selected = it.type == type)
                }
            }
        },
        containerColor = AppTheme.colors.white,
        floatingActionButton = {

        },
        floatingActionButtonPosition = FabPosition.EndOverlay
    ) {
        content(it)
    }
}