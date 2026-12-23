package mappers.table_size

import models.table_size.TableColumnDto
import mappers.BaseMapper
import models.table_size.TableColumns

internal class TableColumnMapper(
    private val columnMapper: ColumnMapper
): BaseMapper<TableColumnDto, TableColumns>() {
    override fun map(item: TableColumnDto): TableColumns {
        return TableColumns(
            item.cols?.map { columnMapper.map(it) }.orEmpty(),
            item.unit.orEmpty()
        )
    }
}