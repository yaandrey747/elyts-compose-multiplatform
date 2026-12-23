package models

import kotlinx.serialization.Serializable

@Serializable
data class CatalogItem(
    val sectionId: String,
    val title: String,
    val brandId: String? = null,
    val imageUrl: String? = null,
    val countItems: String = "",
    val subSelect: Boolean = false,
    var catalogType: CatalogType = CatalogType.SECTION,
    var previousId: String = "",
    var previousTitle: String = "",
    val searchKey: String? = null
) {
    enum class CatalogType {
        SECTION,
        BRAND,
        SEARCH
    }
}