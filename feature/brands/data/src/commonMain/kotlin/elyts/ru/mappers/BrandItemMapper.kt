package elyts.ru.mappers

import elyts.ru.models.BrandItem
import elyts.ru.models.BrandItemDto
import mappers.BaseMapper

internal class BrandItemMapper(
    private val brandElementMapper: BrandElementMapper
): BaseMapper<BrandItemDto, BrandItem>() {
    override fun map(item: BrandItemDto): BrandItem {
        return BrandItem(
            item.letter.orEmpty(),
            item.elements?.map { brandElementMapper.map(it) }.orEmpty()
        )
    }
}