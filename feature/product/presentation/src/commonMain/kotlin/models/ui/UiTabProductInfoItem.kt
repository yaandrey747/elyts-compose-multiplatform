package models.ui

import androidx.compose.runtime.Stable
import elyts.feature.product.presentation.generated.resources.Res
import elyts.feature.product.presentation.generated.resources.product_screen_info_tab_delivery_and_return
import elyts.feature.product.presentation.generated.resources.product_screen_info_tab_description
import elyts.feature.product.presentation.generated.resources.product_screen_info_tab_detail
import org.jetbrains.compose.resources.StringResource

@Stable
data class UiTabProductInfoItem(
    val id: Int,
    val titleResId: StringResource,
    val type: TabType,
    val selected: Boolean = false,
) {
    enum class TabType {
        Detail,
        Description,
        DeliveryAndReturn
    }
}

internal val productInfoTabsList: List<UiTabProductInfoItem> = listOf(
    UiTabProductInfoItem(
        id = 1,
        titleResId = Res.string.product_screen_info_tab_detail,
        type = UiTabProductInfoItem.TabType.Detail,
        selected = true,
    ),
    UiTabProductInfoItem(
        id = 2,
        titleResId = Res.string.product_screen_info_tab_description,
        type = UiTabProductInfoItem.TabType.Description,
        selected = false,
    ),
    UiTabProductInfoItem(
        id = 3,
        titleResId = Res.string.product_screen_info_tab_delivery_and_return,
        type = UiTabProductInfoItem.TabType.DeliveryAndReturn,
        selected = false,
    ),
)
