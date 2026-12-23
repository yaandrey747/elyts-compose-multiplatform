package models.table_size

import models.ProductSizeUnitDto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class ProductTableSizeDto(
    @SerialName("ID_IBLOCK_TYPE_SIZE")
    val idIBlockTypeSize: Int? = null,
    val id: String? = null,
    @SerialName("image_url")
    val imageUrl: String? = null,
    val model: String? = null,
    @SerialName("table_cols")
    val tableCols: List<TableColumnDto>? = null,
    val title: String? = null,
    @SerialName("title_header")
    val titleHeader: String? = null,
    val units: List<ProductSizeUnitDto>? = null
)