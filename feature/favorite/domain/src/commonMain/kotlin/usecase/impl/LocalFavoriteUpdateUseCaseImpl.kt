package usecase.impl

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import models.product.Product
import usecase.LocalFavoriteUpdateUseCase

internal class LocalFavoriteUpdateUseCaseImpl: LocalFavoriteUpdateUseCase {
    private val _productFavorite = MutableSharedFlow<Product>()
    override val productFavorite = _productFavorite.asSharedFlow()

    override suspend fun updateProduct(product: Product) {
        _productFavorite.emit(product)
    }
}