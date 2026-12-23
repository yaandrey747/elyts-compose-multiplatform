package usecase.impl

import BaseResponse
import models.product.UiProductSize
import models.product.mapToUi
import repository.ProductRepository
import usecase.GetAvailableSizesUseCase

internal class GetAvailableSizesUseCaseImpl(
    private val repository: ProductRepository
) : GetAvailableSizesUseCase {
    override suspend fun getAvailableSizes(productId: String): Result<BaseResponse<List<UiProductSize>>> {
        return runCatching { repository.getAvailableSizes(productId) }.mapCatching { baseResponse ->
            baseResponse.copy(result = baseResponse.result?.map { it.mapToUi() })
        }
    }
}