package elyts.ru.repository

import BaseResponse
import models.CityItem

interface CityRepository {
    suspend fun getCity(searchKey: String): BaseResponse<List<CityItem>>
    suspend fun getTopCities(): BaseResponse<List<CityItem>>
}