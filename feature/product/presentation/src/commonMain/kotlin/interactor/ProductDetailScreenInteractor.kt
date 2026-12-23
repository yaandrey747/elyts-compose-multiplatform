package interactor

import BaseInteractor
import BaseResponse
import PageType
import models.table_size.ProductTableSize
import models.product.Product
import models.product.UiProductSize
import models.ui.UiProductDetail


interface ProductDetailScreenInteractor : BaseInteractor {
    suspend fun loadProductDetail(
        productId: String,
        recommendationBlock: String? = null
    ): Result<BaseResponse<UiProductDetail>>

    suspend fun getCategoryId(): Result<String?>
    suspend fun loadImageOnModel(productId: String): Result<BaseResponse<List<Product>>>
    suspend fun loadAvailableSizes(productId: String): Result<BaseResponse<List<UiProductSize>>>
    suspend fun loadTableSize(productId: String): Result<BaseResponse<ProductTableSize>>
    suspend fun loadSetItems(productId: String): Result<BaseResponse<List<Product>>>
    suspend fun initFavorite(product: Product): Result<BaseResponse<Boolean>>

    suspend fun loadScreenData(
        productId: String,
        sizesIds: List<Int>,
        recommendationBlock: String?,
        onProductDetail: Result<UiProductDetail>.() -> Unit,
        onImageOnModel: Result<List<Product>>.() -> Unit,
        onTableSize: Result<ProductTableSize>.() -> Unit,
        onSetItems: Result<List<Product>>.() -> Unit,
        onRecommendAlternatives: Result<List<Product>>.() -> Unit,
        onRecommendRelated: Result<List<Product>>.() -> Unit,
        onWatchRecently: Result<List<Product>>.() -> Unit,
    )

    fun shareProduct(productDetail: UiProductDetail)

    suspend fun addToBasket(product: Product): Result<BaseResponse<Boolean>>

    suspend fun sendEmailToNotice(
        productId: String,
        email: String,
        mindBoxId: Long
    ): Result<BaseResponse<Boolean>>

    suspend fun getPage(pageType: PageType): Result<BaseResponse<String>>
}