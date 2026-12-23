package datasource

import BaseResponse
import io.ktor.client.HttpClient
import models.table_size.ProductTableSizeDto

internal class GetTableSizesDataSource(
    private val httpClient: HttpClient
) {

suspend fun get(productId: String): BaseResponse<ProductTableSizeDto> {
        return BaseResponse(status = true, result = models.table_size.ProductTableSizeDto(title="Таблица размеров", tableCols=emptyList(), units=emptyList()))
    }
}