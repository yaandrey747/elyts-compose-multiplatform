package data.mappers.main

import data.models.response.BannerDto
import domain.models.Banner
import mappers.BaseMapper

class BannerMapper: BaseMapper<BannerDto, Banner>() {
    override fun map(item: BannerDto): Banner {
        return Banner(
            item.id.orEmpty(),
            item.brandId,
            item.cat,
            item.imageUrl.orEmpty(),
            item.title.orEmpty(),
            item.url
        )
    }
}