package mappers.basket

import mappers.product.ProductSizeListMapper
import models.response.basket.ItemBasketDto
import mappers.BaseMapper
import models.Currency
import models.basket.ItemBasket
import utils.orZero

class ItemBasketMapper(private val productSizeListMapper: ProductSizeListMapper) :
    BaseMapper<ItemBasketDto, ItemBasket>() {
    override fun map(item: ItemBasketDto): ItemBasket {
        return ItemBasket(
            id = item.id.orEmpty(),
            basketItemId = item.basketItemId.orEmpty(),
            imageUrl = item.imageUrl.orEmpty(),
            title = item.title.orEmpty(),
            fashionYear = item.fashionYear.orEmpty(),
            model = item.model.orEmpty(),
            code = item.code.orEmpty(),
            sizes = item.sizes?.let { productSizeListMapper.map(it) }.orEmpty(),
            price = item.price.orZero(),
            discountPrice = item.discountPrice.orZero(),
            discount = item.discount.orEmpty(),
            cashback = item.cashback.orZero(),
            currency = item.currency ?: Currency.RUB,
            isFavorite = item.isFavorite ?: false,
            isLastSize = item.isLastSize ?: false,
            imagesUrls = emptyList(),
            isAvailableToBuy = false
        )
    }

}
