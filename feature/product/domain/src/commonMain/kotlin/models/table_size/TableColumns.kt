package models.table_size

import kotlinx.serialization.Serializable

@Serializable
data class TableColumns(
    val cols: List<Column>,
    val unit: String
)