package elyts.ru.usecase.impl

import BaseResponse
import elyts.ru.repository.CityRepository
import elyts.ru.usecase.GetTopCitiesListUseCase
import models.CityItem

internal class GetTopCitiesListUseCaseImpl(
    private val repository: CityRepository
) : GetTopCitiesListUseCase {
    override suspend fun getTopCities(): Result<BaseResponse<List<CityItem>>> {
        return runCatching { repository.getTopCities() }
    }
}