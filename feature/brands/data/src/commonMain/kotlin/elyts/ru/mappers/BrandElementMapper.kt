package elyts.ru.mappers

import elyts.ru.models.BrandElement
import elyts.ru.models.BrandElementDto
import mappers.BaseMapper

internal class BrandElementMapper: BaseMapper<BrandElementDto, BrandElement>() {
    override fun map(item: BrandElementDto): BrandElement {
        return BrandElement(
            id = item.id.orEmpty(),
            title = item.title.orEmpty(),
            imageUrl = item.imageUrl,
            isFavorite = false
        )
    }
}