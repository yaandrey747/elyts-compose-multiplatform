package models.product

import kotlinx.serialization.Serializable
import models.Currency

@Serializable
data class Product(
    override val id: String,
    override val title: String,
    override val cashback: Double,
    override val code: String,
    override val currency: Currency,
    override val discount: List<Double>,
    override val discountPrice: Double,
    override val fashionYear: String,
    override val imageUrl: String,
    override val imagesUrls: List<String>,
    override val isAvailableToBuy: Boolean,
    override val isFavorite: Boolean,
    override val model: String,
    override val price: Double,
    override val sizes: List<ProductSize>?,
    var isDiscount: Boolean = discountPrice != 0.0,
) : CatalogCommonItem, CommonProduct {
    override fun listItemType() = ListItemType.PRODUCT
}

interface CommonProduct {
    val id: String
    val title: String
    val cashback: Double
    val code: String
    val currency: Currency
    val discount: List<Double>
    val discountPrice: Double
    val fashionYear: String
    val imageUrl: String
    val imagesUrls: List<String>
    val isAvailableToBuy: Boolean
    val isFavorite: Boolean
    val model: String
    val price: Double
    val sizes: List<ProductSize>?
}

@Serializable
data class CatalogProductView(
    val products: List<Product>
) : CatalogCommonItem {
    override fun listItemType() = ListItemType.RECYCLER_VIEW
}

data class CatalogTitleView(
    val title: String
) : CatalogCommonItem {
    override fun listItemType() = ListItemType.TITLE
}

data class CatalogProductNotFound(
    val title: String
) : CatalogCommonItem {
    override fun listItemType() = ListItemType.NOT_FOUND
}

interface CatalogCommonItem {
    fun listItemType(): ListItemType
}

enum class ListItemType(val index: Int, val spanSize: Int) {
    PRODUCT(0, 1),
    TITLE(1, 2),
    RECYCLER_VIEW(2, 2),
    NOT_FOUND(3, 2)
}