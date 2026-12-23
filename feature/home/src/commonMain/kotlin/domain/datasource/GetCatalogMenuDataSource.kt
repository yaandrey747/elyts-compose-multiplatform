package domain.datasource

import models.response.TabCategoryItemDto
import BaseResponse

interface GetCatalogMenuDataSource {
    suspend fun getCatalogMenu(): BaseResponse<List<TabCategoryItemDto>>
}