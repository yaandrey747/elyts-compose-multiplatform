package mappers.product

import mappers.BaseMapper
import models.CatalogItem
import models.response.CatalogItemDto

class CatalogItemListMapper(
    private val catalogItemMapper: CatalogItemMapper
): BaseMapper<List<CatalogItemDto>, List<CatalogItem>>() {

    override fun map(item: List<CatalogItemDto>): List<CatalogItem> {
        return item.map { catalogItemMapper.map(it) }
    }
}