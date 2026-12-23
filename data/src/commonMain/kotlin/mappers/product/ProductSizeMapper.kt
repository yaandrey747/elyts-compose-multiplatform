package mappers.product

import mappers.BaseMapper
import models.product.ProductSize
import models.response.product.ProductSizeDto

class ProductSizeMapper : BaseMapper<ProductSizeDto, ProductSize>() {
    override fun map(item: ProductSizeDto): ProductSize {
        return ProductSize(
            id = item.id.orEmpty(),
            title = item.title.orEmpty(),
            subscribe = item.subscribe == true,
            text = item.text.orEmpty(),
            textColor = item.textColor.orEmpty(),
            unit = item.unit.orEmpty(),
            titleSizeFirst = item.titleSizeFirst.orEmpty(),
            titleSizeSecond = item.titleSizeSecond.orEmpty(),
            unitFirst = item.unitFirst.orEmpty(),
            unitSecond = item.unitSecond.orEmpty(),
        )
    }
}