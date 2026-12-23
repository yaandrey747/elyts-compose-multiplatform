package models

import kotlinx.serialization.Serializable
import models.product.ProductSize

@Serializable
data class ProductSizeList(
    var list: List<ProductSize>
)
