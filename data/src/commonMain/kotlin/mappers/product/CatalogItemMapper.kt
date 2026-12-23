package mappers.product

import mappers.BaseMapper
import models.CatalogItem
import models.response.CatalogItemDto

class CatalogItemMapper: BaseMapper<CatalogItemDto, CatalogItem>() {
    override fun map(item: CatalogItemDto): CatalogItem {
        return CatalogItem(
            sectionId = item.id.orEmpty(),
            title = item.title.orEmpty(),
            imageUrl = item.imageUrl.orEmpty(),
            countItems = item.countItems.orEmpty(),
            subSelect = item.subSelect ?: false
        )
    }
}