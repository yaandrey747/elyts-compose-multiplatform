package usecase

import BaseResponse
import models.product.UiProductSize


interface GetAvailableSizesUseCase {
    suspend fun getAvailableSizes(productId: String): Result<BaseResponse<List<UiProductSize>>>
}