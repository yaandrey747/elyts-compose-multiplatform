package elyts.ru.usecase

import BaseResponse
import models.CityItem

interface GetTopCitiesListUseCase {
    suspend fun getTopCities(): Result<BaseResponse<List<CityItem>>>
}