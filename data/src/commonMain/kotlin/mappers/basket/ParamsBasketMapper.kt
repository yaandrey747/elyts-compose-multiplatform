package mappers.basket

import models.response.basket.ParamsBasketDto
import mappers.BaseMapper
import models.basket.ParamsBasket

class ParamsBasketMapper : BaseMapper<ParamsBasketDto, ParamsBasket>() {
    override fun map(item: ParamsBasketDto): ParamsBasket {
        return ParamsBasket(
            title = item.title.orEmpty(),
            value = item.value.orEmpty(),
            color = item.color.orEmpty(),
            bold = item.bold ?: false,
            showCurrency = item.showCurrency ?: false,
        )
    }
}
