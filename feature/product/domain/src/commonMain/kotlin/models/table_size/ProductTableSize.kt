package models.table_size

import kotlinx.serialization.Serializable

@Serializable
data class ProductTableSize(
    val idIBlockTypeSize: Int,
    val id: String,
    val imageUrl: String,
    val model: String,
    val tableCols: List<TableColumns>,
    val title: String,
    val titleHeader: String,
    val units: List<ProductSizeUnit>
) {
    companion object {
        val Empty = ProductTableSize(
            idIBlockTypeSize = 0,
            id = "",
            imageUrl = "",
            model = "",
            tableCols = listOf(),
            title = "",
            titleHeader = "",
            units = listOf()
        )
    }
}