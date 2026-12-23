package elyts.ru.mappers

import elyts.ru.models.BrandElement
import elyts.ru.models.BrandFavoriteElementDto
import mappers.BaseMapper

internal class BrandFavoriteListItemMapper(
    private val itemMapper: BrandFavoriteItemMapper
): BaseMapper<List<BrandFavoriteElementDto>?, List<BrandElement>>() {
    override fun map(item: List<BrandFavoriteElementDto>?): List<BrandElement> {
        return item?.map { itemMapper.map(it) }.orEmpty()
    }
}

internal class BrandFavoriteItemMapper: BaseMapper<BrandFavoriteElementDto, BrandElement>() {
    override fun map(item: BrandFavoriteElementDto): BrandElement {
        return BrandElement(
            id = item.id.orEmpty(),
            title = item.title.orEmpty(),
            imageUrl = item.imageUrl,
            isFavorite = true
        )
    }
}