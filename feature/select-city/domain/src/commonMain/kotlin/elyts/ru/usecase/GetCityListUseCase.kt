package elyts.ru.usecase

import BaseResponse
import models.CityItem

interface GetCityListUseCase {
    suspend fun getCity(searchKey: String): Result<BaseResponse<List<CityItem>>>
}