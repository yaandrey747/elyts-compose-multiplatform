package elyts.ru.usecase.impl

import BaseResponse
import elyts.ru.repository.CityRepository
import elyts.ru.usecase.GetCityListUseCase
import models.CityItem

internal class GetCityListUseCaseImpl(
    private val repository: CityRepository,
): GetCityListUseCase {
    override suspend fun getCity(searchKey: String): Result<BaseResponse<List<CityItem>>> {
        return runCatching { repository.getCity(searchKey) }
    }
}