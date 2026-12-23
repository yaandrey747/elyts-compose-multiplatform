package mappers.table_size

import models.ProductSizeUnitDto
import mappers.BaseMapper
import models.table_size.ProductSizeUnit

internal class ProductSizeUnitMapper: BaseMapper<ProductSizeUnitDto, ProductSizeUnit>() {
    override fun map(item: ProductSizeUnitDto): ProductSizeUnit {
        return ProductSizeUnit(item.id.orEmpty(), item.title.orEmpty())
    }
}