package mappers

import models.OtherColor
import models.OtherColorDto

internal class OtherColorMapper : BaseMapper<OtherColorDto, OtherColor>() {
    override fun map(item: OtherColorDto): OtherColor {
        return OtherColor(
            id = item.id.orEmpty(),
            colorHex = item.colorHex.orEmpty(),
            colorValue = item.colorValue.orEmpty(),
            colorXml = item.colorXml.orEmpty(),
            imageUrl = item.imageUrl.orEmpty()
        )
    }
}