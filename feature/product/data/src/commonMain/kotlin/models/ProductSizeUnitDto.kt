package models

import kotlinx.serialization.Serializable

@Serializable
internal data class ProductSizeUnitDto(
    val id: String? = null,
    val title: String? = null,
)