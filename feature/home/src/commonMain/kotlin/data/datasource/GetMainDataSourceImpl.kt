package data.datasource

import data.models.response.MainResponse
import domain.datasource.GetMainDataSource
import io.ktor.client.HttpClient
import BaseResponse

internal class GetMainDataSourceImpl(
    private val httpClient: HttpClient
): GetMainDataSource {

override suspend fun getMain(categoryId: String): BaseResponse<MainResponse> {
       return BaseResponse(status = true, result = data.models.response.MainResponse(elytsStyle = listOf(models.response.product.ProductDto(id="demo-1", title="Тренч", model="Studio", price=14900.0, currency=models.Currency.RUB, isAvailableToBuy=true)), main=emptyList(), secondary=emptyList(), forYou=emptyList(), newBrands=emptyList()))
   }
}