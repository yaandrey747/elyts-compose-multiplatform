package models.table_size

import kotlinx.serialization.Serializable

@Serializable
internal data class ColumnDto(
    val col1: String? = null,
    val col2: String? = null,
)