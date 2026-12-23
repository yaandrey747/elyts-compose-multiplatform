package models

import models.product.Product

data class ProductPagination(
    val paginationData: PaginationData,
    val products: List<Product>
)

data class PaginationData(
    val limit: Int,
    val totalCount: Int,
    val currentPage: Int,
    val totalPageCount: Int,
)
