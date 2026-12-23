package models.product

import kotlinx.serialization.Serializable

@Serializable
data class ProductSize(
    val id: String,
    val title: String,
    val titleSizeFirst: String,
    val titleSizeSecond: String?,
    val subscribe: Boolean,
    val text: String,
    val textColor: String,
    val unitFirst: String,
    val unitSecond: String?,
    val unit: String,
    var isSelected: Boolean = false
)