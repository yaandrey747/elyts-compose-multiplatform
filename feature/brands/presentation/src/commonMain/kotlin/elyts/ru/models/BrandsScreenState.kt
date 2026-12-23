package elyts.ru.models

import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.runtime.Stable
import models.TabCategoryItem

@Stable
internal data class BrandsScreenState(
    val state: State = State.Preload,
    val categoryId: String = "",
    val isLoading: Boolean = true,
    val searchQuery: String = "",
    val tabs: List<TabCategoryItem> = emptyList(),
    val data: List<BrandUI> = emptyList(),
    val alphabet: List<String> = emptyList(),
    val basketItemCount: Int = 0,
    val lazyGridState: LazyGridState = LazyGridState(),
) {
    enum class State {
        Preload,
        Default,
        Search,
        EmptySearch
    }
}