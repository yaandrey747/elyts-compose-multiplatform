package usecase

import kotlinx.coroutines.flow.SharedFlow
import models.product.Product

interface LocalFavoriteUpdateUseCase {
    val productFavorite: SharedFlow<Product>
    suspend fun updateProduct(product: Product)
}