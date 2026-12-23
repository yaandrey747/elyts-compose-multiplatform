package mappers.table_size

import models.table_size.ColumnDto
import mappers.BaseMapper
import models.table_size.Column

internal class ColumnMapper: BaseMapper<ColumnDto, Column>() {
    override fun map(item: ColumnDto): Column {
        return Column(item.col1.orEmpty(), item.col2.orEmpty())
    }
}