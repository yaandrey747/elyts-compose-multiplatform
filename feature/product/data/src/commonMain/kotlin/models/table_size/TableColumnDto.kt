package models.table_size

import kotlinx.serialization.Serializable

@Serializable
internal data class TableColumnDto(
    val cols: List<ColumnDto>? = null,
    val unit: String? = null
)