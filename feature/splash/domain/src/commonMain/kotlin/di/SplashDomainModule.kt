package di

import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.bind
import org.koin.dsl.module
import usecase.SplashInteractor
import usecase.impl.SplashInteractorImpl

val splashDomainModule = module {
    factoryOf(::SplashInteractorImpl) bind SplashInteractor::class
}