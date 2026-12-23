package datasource

import BaseResponse
import io.ktor.client.HttpClient
import models.response.product.ProductDto

internal class GetImageOnModelDataSource(
    private val httpClient: HttpClient
) {

suspend fun get(productId: String): BaseResponse<List<ProductDto>> {
        return BaseResponse(status = true, result = emptyList())
    }
}