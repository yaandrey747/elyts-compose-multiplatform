package elyts.ru.datasource

import BaseResponse
import elyts.ru.models.CityItemDto
import io.ktor.client.HttpClient
internal class GetCityDataSource(
    private val httpClient: HttpClient
) {
suspend fun getCity(searchKey: String): BaseResponse<List<CityItemDto>> {
        return BaseResponse(status = true, result = listOf(elyts.ru.models.CityItemDto("demo-city","Город демо","Демо-регион")).filter { it.title.orEmpty().contains(searchKey, ignoreCase=true) })
    }
}