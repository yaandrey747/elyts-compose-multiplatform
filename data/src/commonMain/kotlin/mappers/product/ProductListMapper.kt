package mappers.product

import mappers.BaseMapper
import models.product.Product
import models.response.product.ProductDto

class ProductListMapper(
    private val productMapper: ProductMapper
): BaseMapper<List<ProductDto>, List<Product>>() {
    override fun map(item: List<ProductDto>): List<Product> {
        return if (item.isEmpty()) emptyList() else item.map { productMapper.map(it) }
    }
}