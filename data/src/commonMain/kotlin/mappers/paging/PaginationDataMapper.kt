package mappers.paging

import mappers.BaseMapper
import models.PaginationData
import PaginationDto
import utils.orZero

class PaginationDataMapper: BaseMapper<PaginationDto?, PaginationData>() {
    override fun map(item: PaginationDto?): PaginationData {
        return PaginationData(
            item?.limit.orZero(),
            item?.totalCount.orZero(),
            item?.pagenOne.orZero(),
            item?.totalPageCount.orZero()
        )
    }
}