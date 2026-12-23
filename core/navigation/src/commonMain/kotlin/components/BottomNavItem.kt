package components

import androidx.compose.runtime.Stable
import elyts.core.common.generated.resources.Res
import elyts.core.common.generated.resources.basket
import elyts.core.common.generated.resources.brands
import elyts.core.common.generated.resources.catalog
import elyts.core.common.generated.resources.ic_bag
import elyts.core.common.generated.resources.ic_brands
import elyts.core.common.generated.resources.ic_card
import elyts.core.common.generated.resources.ic_category
import elyts.core.common.generated.resources.ic_home
import elyts.core.common.generated.resources.main
import elyts.core.common.generated.resources.profile
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource
import utils.BindToType


@Stable
data class BottomNavItem(
    val type: BottomNavItemType,
    @BindToType(StringResource::class)
    val title: StringResource,
    @BindToType(DrawableResource::class)
    val icon: DrawableResource,
    var selected: Boolean = false
)

enum class BottomNavItemType {
    Main, Catalog, Brands, Basket, Profile
}

val bottomItemsList = listOf(
    BottomNavItem(
        type = BottomNavItemType.Main,
        title = Res.string.main,
        icon = Res.drawable.ic_home,
    ),
    BottomNavItem(
        type = BottomNavItemType.Brands,
        title = Res.string.brands,
        icon = Res.drawable.ic_brands,
    ),
    BottomNavItem(
        type = BottomNavItemType.Catalog,
        title = Res.string.catalog,
        icon = Res.drawable.ic_category,
    ),
    BottomNavItem(
        type = BottomNavItemType.Basket,
        title = Res.string.basket,
        icon = Res.drawable.ic_bag,
    ),
    BottomNavItem(
        type = BottomNavItemType.Profile,
        title = Res.string.profile,
        icon = Res.drawable.ic_card,
    ),
)