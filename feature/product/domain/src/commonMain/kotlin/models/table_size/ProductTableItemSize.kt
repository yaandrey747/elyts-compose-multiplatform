package models.table_size

import kotlinx.serialization.Serializable

@Serializable
data class ProductTableItemSize(
    val id: String,
    val unit: String,
    val size: String
)
