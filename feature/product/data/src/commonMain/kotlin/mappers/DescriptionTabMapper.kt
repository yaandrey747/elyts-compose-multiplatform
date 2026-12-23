package mappers

import mappers.BaseMapper
import models.DescriptionTab
import models.DescriptionTabDto

internal class DescriptionTabMapper: BaseMapper<DescriptionTabDto, DescriptionTab>() {
    override fun map(item: DescriptionTabDto): DescriptionTab {
        return DescriptionTab(
            title = item.title,
            elements = item.elements
        )
    }
}