package repository

import models.ProductDetail
import models.table_size.ProductTableSize
import models.product.Product
import models.product.ProductSize
import BaseResponse

interface ProductRepository {

    suspend fun getDetailProduct(
        productId: String,
        recommendationBlockName: String?
    ): BaseResponse<ProductDetail>
    suspend fun getImageModel(productId: String): BaseResponse<List<Product>>
    suspend fun getAvailableSizes(productId: String): BaseResponse<List<ProductSize>>
    suspend fun getTableSize(productId: String): BaseResponse<ProductTableSize>
    suspend fun getSetForProduct(productId: String): BaseResponse<List<Product>>
    suspend fun getCategoryId(): String?
}
