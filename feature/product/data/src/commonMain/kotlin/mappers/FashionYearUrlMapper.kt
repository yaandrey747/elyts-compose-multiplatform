package mappers

import models.FashionYearUrl
import models.FashionYearUrlDto

internal class FashionYearUrlMapper: BaseMapper<FashionYearUrlDto, FashionYearUrl>() {
    override fun map(item: FashionYearUrlDto): FashionYearUrl {
        return FashionYearUrl(
            propId = item.propId,
            value = item.value
        )
    }
}
