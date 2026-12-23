package elyts.ru.mappers

import elyts.ru.models.CityItemDto
import mappers.BaseMapper
import models.CityItem

internal class CityMapper: BaseMapper<CityItemDto, CityItem>() {
    override fun map(item: CityItemDto): CityItem {
        return CityItem(
            item.id.orEmpty(),
            item.title.orEmpty(),
            item.region.orEmpty()
        )
    }
}