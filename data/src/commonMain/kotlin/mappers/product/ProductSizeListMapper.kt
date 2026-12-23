package mappers.product

import mappers.BaseMapper
import models.product.ProductSize
import models.response.product.ProductSizeDto

class ProductSizeListMapper(
    private val productSizeMapper: ProductSizeMapper
): BaseMapper<List<ProductSizeDto>, List<ProductSize>>() {
    override fun map(item: List<ProductSizeDto>): List<ProductSize> {
        return item.map { productSizeMapper.map(it) }
    }
}