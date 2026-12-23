package mappers

import models.BtnProduct
import models.btn.BtnDto

internal class BtnMapper : BaseMapper<BtnDto, BtnProduct>() {
    override fun map(item: BtnDto): BtnProduct {
        return BtnProduct(
            id = item.id.orEmpty(),
            title = item.title.orEmpty(),
            subtitle = item.subtitle.orEmpty(),
            iconUrl = "",
        )
    }
}