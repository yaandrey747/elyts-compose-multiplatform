package data.mappers.main

import data.models.response.MainResponse
import domain.models.MainScreenData
import mappers.BaseMapper
import mappers.product.ProductMapper

class MainMapper(
    private val bannerMapper: BannerMapper,
    private val productMapper: ProductMapper
) : BaseMapper<MainResponse, MainScreenData>() {
    override fun map(item: MainResponse): MainScreenData {
        return MainScreenData(
            main = item.main?.map { bannerMapper.map(it) }.orEmpty(),
            elytsStyle = item.elytsStyle?.map { productMapper.map(it) }.orEmpty(),
            elytsStyleId = item.elytsStyleCategoryId.orEmpty(),
            newBrands = item.newBrands?.map { bannerMapper.map(it) }.orEmpty(),
            forYou = item.forYou?.map { bannerMapper.map(it) }.orEmpty(),
            secondary = item.secondary?.map { bannerMapper.map(it) }.orEmpty()
        )
    }
}