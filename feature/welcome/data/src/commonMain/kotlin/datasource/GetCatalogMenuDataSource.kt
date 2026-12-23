package datasource

import models.response.TabCategoryItemDto
import BaseResponse

internal interface GetCatalogMenuDataSource {
    suspend fun getCatalogMenu(): BaseResponse<List<TabCategoryItemDto>>
}