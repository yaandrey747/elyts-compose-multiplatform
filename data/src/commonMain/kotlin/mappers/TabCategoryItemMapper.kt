package mappers

import models.TabCategoryItem
import models.response.TabCategoryItemDto

class TabCategoryItemMapper : BaseMapper<TabCategoryItemDto, TabCategoryItem>() {
    override fun map(item: TabCategoryItemDto): TabCategoryItem {
        return TabCategoryItem(
            item.id.orEmpty(),
            item.title.orEmpty()
        )
    }
}

class TabCategoriesListMapper(
    private val tabCategoryItemMapper: TabCategoryItemMapper
) : BaseMapper<List<TabCategoryItemDto>, List<TabCategoryItem>>() {
    override fun map(item: List<TabCategoryItemDto>): List<TabCategoryItem> {
        return item.map { tabCategoryItemMapper.map(it) }
    }
}