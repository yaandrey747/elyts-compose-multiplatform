package datasource

import BaseResponse
import io.ktor.client.HttpClient
import models.response.TabCategoryItemDto

internal class GetCatalogMenuDataSourceImpl(
    private val httpClient: HttpClient
) : GetCatalogMenuDataSource {
override suspend fun getCatalogMenu(): BaseResponse<List<TabCategoryItemDto>> {
        return BaseResponse(status = true, result = listOf(models.response.TabCategoryItemDto("women","Женское"), models.response.TabCategoryItemDto("men","Мужское")))
    }
}