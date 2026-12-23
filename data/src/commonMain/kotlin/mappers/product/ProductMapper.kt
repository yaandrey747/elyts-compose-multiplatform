package mappers.product

import mappers.BaseMapper
import models.Currency
import models.product.Product
import models.response.product.ProductDto
import utils.orZero

class ProductMapper(
    private val productSizeMapper: ProductSizeMapper,
): BaseMapper<ProductDto, Product>() {
    override fun map(item: ProductDto): Product {
        return Product(
            id = item.id.orEmpty(),
            cashback = item.cashback.orZero(),
            code = item.code.orEmpty(),
            currency = item.currency ?: Currency.RUB,
            discount = item.discount.orEmpty(),
            discountPrice = item.discountPrice.orZero(),
            fashionYear = item.fashionYear.orEmpty(),
            imagesUrls = item.imagesUrls.orEmpty(),
            imageUrl = item.imageUrl.orEmpty(),
            isAvailableToBuy = item.isAvailableToBuy == true,
            isFavorite = item.isFavorite == true,
            model = item.model.orEmpty(),
            price = item.price.orZero(),
            sizes = item.sizes?.map { productSizeMapper.map(it) }.orEmpty(),
            title = item.title.orEmpty()
        )
    }
}