package elyts.ru.repository

import BaseResponse
import elyts.ru.datasource.GetCityDataSource
import elyts.ru.datasource.GetTopCitiesDataSource
import elyts.ru.mappers.CityMapper
import mappers.Mappers
import models.CityItem

internal class CityRepositoryImpl(
    private val dataSource: GetCityDataSource,
    private val getTopCitiesDataSource: GetTopCitiesDataSource,
    private val mapper: CityMapper,
): CityRepository, Mappers {
    override suspend fun getCity(searchKey: String): BaseResponse<List<CityItem>> {
        return dataSource.getCity(searchKey).run {
            mapResponseList(response = this, mapper = mapper)
        }
    }

    override suspend fun getTopCities(): BaseResponse<List<CityItem>> {
        return getTopCitiesDataSource.getTopCities().run {
            mapResponseList(response = this, mapper = mapper)
        }
    }
}