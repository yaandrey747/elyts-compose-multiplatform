package elyts.ru.mappers

import elyts.ru.models.BrandLetter
import elyts.ru.models.BrandLetterDto
import mappers.BaseMapper

internal class BrandLetterMapper: BaseMapper<BrandLetterDto, BrandLetter>() {
    override fun map(item: BrandLetterDto): BrandLetter {
        return BrandLetter(item.letter.orEmpty())
    }
}