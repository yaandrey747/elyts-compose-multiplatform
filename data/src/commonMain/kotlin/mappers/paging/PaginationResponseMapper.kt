package mappers.paging

import mappers.BaseMapper
import models.ProductPagination
import BaseResponse
import PaginationResponse
import models.response.product.ProductDto

class PaginationResponseMapper(
    private val paginationMapper: PaginationMapper
): BaseMapper<PaginationResponse<List<ProductDto>>, BaseResponse<ProductPagination>>() {
    override fun map(item: PaginationResponse<List<ProductDto>>): BaseResponse<ProductPagination> {
        return BaseResponse(
            status = item.status,
            errorCode = item.errorCode,
            errorMessage = item.errorMessage,
            result = paginationMapper.map(item)
        )
    }
}