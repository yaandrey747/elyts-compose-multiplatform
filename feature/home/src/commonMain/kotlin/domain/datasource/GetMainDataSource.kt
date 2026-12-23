package domain.datasource

import data.models.response.MainResponse
import BaseResponse

interface GetMainDataSource {
    suspend fun getMain(categoryId: String): BaseResponse<MainResponse>
}