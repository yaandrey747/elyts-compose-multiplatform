package data.datasource

import data.models.response.CheckUpdateAppResponse
import domain.datasource.UpdateAppAndroidDataSource
import io.ktor.client.HttpClient
import BaseResponse

internal class UpdateAppAndroidDataSourceImpl(
    private val httpClient: HttpClient
) : UpdateAppAndroidDataSource {

override suspend fun checkUpdateApp(versionApp: String): BaseResponse<CheckUpdateAppResponse?> {
        return BaseResponse(status = true, result = data.models.response.CheckUpdateAppResponse(null,null,false))
    }
}