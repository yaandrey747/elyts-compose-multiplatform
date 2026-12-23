package di

import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.bind
import org.koin.dsl.module
import repository.SplashRepository
import repository.SplashRepositoryImpl

val splashDataModule = module {
    factoryOf(::SplashRepositoryImpl) bind SplashRepository::class
}