package elyts.ru.datasource

import BaseResponse
import elyts.ru.models.CityItemDto
import io.ktor.client.HttpClient
internal class GetTopCitiesDataSource(
    private val httpClient: HttpClient
) {
suspend fun getTopCities(): BaseResponse<List<CityItemDto>> {
        return BaseResponse(status = true, result = listOf(elyts.ru.models.CityItemDto("demo-city","Город демо","Демо-регион")))
    }
}