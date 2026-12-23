package mappers.table_size

import models.table_size.ProductTableSizeDto
import mappers.BaseMapper
import models.table_size.ProductTableSize
import utils.orZero

internal class ProductTableSizeMapper(
    private val tableColumnMapper: TableColumnMapper,
    private val unitMapper: ProductSizeUnitMapper
): BaseMapper<ProductTableSizeDto, ProductTableSize>() {
    override fun map(item: ProductTableSizeDto): ProductTableSize {
        return ProductTableSize(
            item.idIBlockTypeSize.orZero(),
            item.id.orEmpty(),
            item.imageUrl.orEmpty(),
            item.model.orEmpty(),
            item.tableCols?.map { tableColumnMapper.map(it) }.orEmpty(),
            item.title.orEmpty(),
            item.titleHeader.orEmpty(),
            item.units?.map { unitMapper.map(it) }.orEmpty()
        )
    }
}