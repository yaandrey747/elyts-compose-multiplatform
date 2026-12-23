package domain.datasource

import data.models.response.CheckUpdateAppResponse
import BaseResponse

interface UpdateAppAndroidDataSource {
    suspend fun checkUpdateApp(versionApp: String): BaseResponse<CheckUpdateAppResponse?>
}