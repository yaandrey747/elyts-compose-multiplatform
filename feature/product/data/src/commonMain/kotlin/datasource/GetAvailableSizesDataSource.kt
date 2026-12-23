package datasource

import BaseResponse
import io.ktor.client.HttpClient
import models.response.product.ProductSizeDto

internal class GetAvailableSizesDataSource(
    private val httpClient: HttpClient
) {

suspend fun get(productId: String): BaseResponse<List<ProductSizeDto>> {
        return BaseResponse(status = true, result = listOf(models.response.product.ProductSizeDto(id="s", title="S", titleSizeFirst="S"), models.response.product.ProductSizeDto(id="m", title="M", titleSizeFirst="M")))
    }
}