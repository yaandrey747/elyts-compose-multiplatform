package datasource

import BaseResponse
import io.ktor.client.HttpClient
import models.ProductDetailDto

internal class GetProductDetailDataSource(
    private val httpClient: HttpClient
) {

suspend fun get(
        productId: String,
        recommendationBlockId: String?
    ): BaseResponse<ProductDetailDto> {
        return BaseResponse(status = true, result = models.ProductDetailDto(id=productId, article="DEMO-01", brand="Studio", color="Бежевый", currency=models.Currency.RUB, imagesUrls=emptyList(), isAvailableToBuy=true, isFavorite=false, itemDescription="Учебный товар", material="Хлопок", model="Тренч", price=14900.0, sizes=listOf(models.response.product.ProductSizeDto(id="s", title="S", titleSizeFirst="S")), title="Тренч"))
    }
}