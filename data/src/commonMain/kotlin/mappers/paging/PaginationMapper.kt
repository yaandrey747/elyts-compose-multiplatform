package mappers.paging

import mappers.product.ProductListMapper
import mappers.BaseMapper
import models.ProductPagination
import PaginationResponse
import models.response.product.ProductDto

class PaginationMapper(
    private val productListMapper: ProductListMapper,
    private val paginationDataMapper: PaginationDataMapper
): BaseMapper<PaginationResponse<List<ProductDto>>, ProductPagination>() {
    override fun map(item: PaginationResponse<List<ProductDto>>): ProductPagination {
        return ProductPagination(
            paginationData = paginationDataMapper.map(item.pagination),
            products = productListMapper.map(item.result.orEmpty())
        )
    }
}