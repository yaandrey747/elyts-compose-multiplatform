package di

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import usecase.GetAvailableSizesUseCase
import usecase.impl.GetAvailableSizesUseCaseImpl

val productDetailDomainModule = module {
    singleOf(::GetAvailableSizesUseCaseImpl) bind GetAvailableSizesUseCase::class
}