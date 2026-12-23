package interactor.impl

import BaseResponse
import PageType
import repository.ProductRepository
import models.table_size.ProductTableSize
import interactor.ProductDetailScreenInteractor
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import mappers.mapToIoModel
import models.product.Product
import models.product.UiProductSize
import models.product.UnitSize
import models.product.mapToUi
import models.ui.UiProductDetail
import resultOrThrow

internal class ProductDetailScreenInteractorImpl(
    private val coroutineDispatcher: CoroutineDispatcher,
    private val productRepository: ProductRepository,
//    private val recommendationsUseCase: RecommendationsUseCase,
//    private val basketUseCase: BasketUseCase,
//    private val favoriteUseCase: FavoriteRemoteDataSource,
//    private val favoriteUpdateUseCase: FavoriteUpdateUseCase,
//    private val sharedUseCase: SharedUseCase,
//    private val subscribeUseCase: SubscribeUseCase,
//    private val profileUseCase: ProfileUseCase,
) : ProductDetailScreenInteractor {

    override suspend fun loadProductDetail(
        productId: String,
        recommendationBlock: String?
    ): Result<BaseResponse<UiProductDetail>> {
        return runCatching {
            productRepository.getDetailProduct(productId, recommendationBlock).run {
                copy(result = result?.mapToIoModel())
            }
        }
    }

    override suspend fun getCategoryId(): Result<String?> {
        return runCatching { productRepository.getCategoryId() }
    }

    override suspend fun loadImageOnModel(productId: String): Result<BaseResponse<List<Product>>> {
        return runCatching { productRepository.getImageModel(productId = productId) }
    }

    override suspend fun loadAvailableSizes(productId: String): Result<BaseResponse<List<UiProductSize>>> {
        return runCatching {
            productRepository.getAvailableSizes(productId = productId).run {
                copy(result = result?.map { productSize -> productSize.mapToUi() })
            }
        }
    }

    override suspend fun loadTableSize(productId: String): Result<BaseResponse<ProductTableSize>> {
        return runCatching { productRepository.getTableSize(productId = productId) }
    }

    override suspend fun loadSetItems(productId: String): Result<BaseResponse<List<Product>>> {
        return runCatching { productRepository.getSetForProduct(productId = productId) }
    }

    override suspend fun initFavorite(product: Product): Result<BaseResponse<Boolean>> {
//        favoriteUpdateUseCase.updateProduct(product.copy(isFavorite = !product.isFavorite))
//        return if (product.isFavorite) {
//            deleteFromFavoriteProduct(product.copy(isFavorite = false))
//        } else {
//            addToFavoriteProduct(product.copy(isFavorite = true))
//        }

        TODO()
    }

    private suspend fun addToFavoriteProduct(product: Product): Result<BaseResponse<Boolean>> {
//        return runCatching { favoriteUseCase.addToFavorite(productId = product.id) }.onFailure {
//            favoriteUpdateUseCase.updateProduct(product = product.copy(isFavorite = false))
//        }
        TODO()
    }

    private suspend fun deleteFromFavoriteProduct(product: Product): Result<BaseResponse<Boolean>> {
//        return runCatching { favoriteUseCase.deleteFromFavorite(productId = product.id) }.onFailure {
//            favoriteUpdateUseCase.updateProduct(product = product.copy(isFavorite = true))
//        }

        TODO()
    }

    override suspend fun loadScreenData(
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
    ) {
        withContext(coroutineDispatcher) {
            launch {
                onProductDetail(
                    loadProductDetail(
                        productId = productId,
                        recommendationBlock = recommendationBlock
                    ).mapCatching { response ->
                        val responseSizes =
                            loadAvailableSizes(productId = productId).mapCatching { value: BaseResponse<List<UiProductSize>> ->
                                val ids = when {
                                    !value.result.isNullOrEmpty() -> value.result?.map { it.id.toInt() }
                                        .orEmpty()

                                    sizesIds.isNotEmpty() -> sizesIds
                                    else -> listOf(productId.toInt())
                                }

//                                launch {
//                                    onRecommendAlternatives(
//                                        recommendationsUseCase.getRecommendAlternatives(*ids.toIntArray())
//                                            .mapCatching { it.resultOrThrow() }
//                                    )
//                                }
//
//                                launch {
//                                    onRecommendRelated(
//                                        recommendationsUseCase.getRecommendRelated(*ids.toIntArray())
//                                            .mapCatching { it.resultOrThrow() }
//                                    )
//                                }
//
//                                launch {
//                                    onWatchRecently(
//                                        recommendationsUseCase.getWatchRecently()
//                                            .mapCatching { it.resultOrThrow().take(10) }
//                                    )
//                                }

                                value.result.orEmpty()
                            }

                        val sizes = responseSizes.getOrNull()

                        val productDetail = response.resultOrThrow()
                        productDetail.copy(
                            sizes = sizes?.mapIndexed { index, uiProductSize ->
                                uiProductSize.copy(
                                    isSelected = if (index == 0) {
                                        when {
                                            sizes.size == 1 -> true
                                            sizes.all { it.subscribe } -> true
                                            else -> uiProductSize.isSelected
                                        }
                                    } else {
                                        uiProductSize.isSelected
                                    }
                                )
                            },
                            unitSize = sizes?.firstOrNull()?.unitSize ?: UnitSize.SingleLine(""),
                            otherColor = productDetail.otherColor.map { otherColor ->
                                otherColor.copy(
                                    selected = otherColor.id == productDetail.id
                                )
                            },

                            )
                    }
                )
            }

            launch { onImageOnModel(loadImageOnModel(productId = productId).mapCatching { it.resultOrThrow() }) }

            launch { onSetItems(loadSetItems(productId = productId).mapCatching { it.resultOrThrow() }) }

            launch { onTableSize(loadTableSize(productId = productId).mapCatching { it.resultOrThrow() }) }
        }
    }

    override fun shareProduct(productDetail: UiProductDetail) {
//        sharedUseCase.shareProduct(
//            context = context,
//            title = productDetail.title,
//            url = productDetail.url,
//            imageUrl = productDetail.imagesUrls.firstOrNull().orEmpty()
//        )
    }

    override suspend fun addToBasket(product: Product): Result<BaseResponse<Boolean>> {
//        return basketUseCase.addItemToBasket(product = product).onSuccess {
//            runMethod(method = { basketUseCase.getBasket() })
//        }

        TODO()
    }

    override suspend fun sendEmailToNotice(
        productId: String,
        email: String,
        mindBoxId: Long
    ): Result<BaseResponse<Boolean>> {
//        return subscribeUseCase.subscribeProduct(
//            productId = productId,
//            email = email,
//            mindboxId = mindBoxId
//        )

        TODO()
    }

    override suspend fun getPage(pageType: PageType): Result<BaseResponse<String>> {
//        return profileUseCase.pages(page = pageType.text)

        TODO()
    }
}