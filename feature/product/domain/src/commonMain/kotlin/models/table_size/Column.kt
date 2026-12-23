package models.table_size

import kotlinx.serialization.Serializable

@Serializable
data class Column(
    val col1: String,
    val col2: String
)