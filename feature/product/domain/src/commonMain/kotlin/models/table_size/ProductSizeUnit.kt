package models.table_size

import kotlinx.serialization.Serializable

@Serializable
data class ProductSizeUnit(
    val id: String,
    val title: String
)