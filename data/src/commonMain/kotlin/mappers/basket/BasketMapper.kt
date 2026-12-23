package mappers.basket

import mappers.BaseMapper
import models.Currency
import models.basket.Basket
import models.response.basket.BasketDto
import utils.orZero

class BasketMapper(
    private val paramsBasketMapper: ParamsBasketMapper,
    private val itemBasketMapper: ItemBasketMapper
) : BaseMapper<BasketDto, Basket>() {
    override fun map(item: BasketDto): Basket {
        return Basket(
            price = item.price.orZero(),
            discountPrice = item.discountPrice.orZero(),
            totalPrice = item.totalPrice.orZero(),
            cashback = item.cashback.orZero(),
            textBottom = item.textBottom ?: "",
            currency = item.currency ?: Currency.RUB,
            isPromoCodeApplied = item.isPromoCodeApplied ?: false,
            params = item.params?.map { paramsBasketMapper.map(it) }.orEmpty(),
            items = item.items?.map { itemBasketMapper.map(it) }.orEmpty(),
            couponResultText = item.couponResultText
        )
    }
}